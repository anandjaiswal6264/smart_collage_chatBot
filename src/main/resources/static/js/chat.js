
// CONFIGURATION & STATE

const SESSION_ID = 'session_' + Date.now() + '_' + Math.random().toString(36).substr(2, 9);
let isProcessing = false;
let isVoiceActive = false;
let recognition = null;


// INITIALIZATION
// ============================================
document.addEventListener('DOMContentLoaded', () => {
    initDarkMode();
    initVoiceRecognition();
    checkPendingQuestion();
    document.getElementById('messageInput').focus();
});


// DARK MODE

function initDarkMode() {
    const darkToggle = document.getElementById('darkModeToggle');
    if (localStorage.getItem('darkMode') === 'true') {
        document.body.classList.add('dark-mode');
        darkToggle.innerHTML = '<i class="fas fa-sun"></i>';
    }
    darkToggle.addEventListener('click', () => {
        document.body.classList.toggle('dark-mode');
        const isDark = document.body.classList.contains('dark-mode');
        localStorage.setItem('darkMode', isDark);
        darkToggle.innerHTML = isDark ? '<i class="fas fa-sun"></i>' : '<i class="fas fa-moon"></i>';
    });
}
// MESSAGE HANDLING

function handleKeyPress(event) {
    if (event.key === 'Enter' && !event.shiftKey) {
        event.preventDefault();
        sendMessage();
    }
}

async function sendMessage() {
    const input = document.getElementById('messageInput');
    const message = input.value.trim();

    if (!message || isProcessing) return;

    isProcessing = true;
    input.value = '';

    // Add user message to chat
    addMessage(message, 'user');

    // Show typing indicator
    showTypingIndicator();

    try {
        const response = await fetch('/api/chat', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                message: message,
                sessionId: SESSION_ID
            })
        });

        if (!response.ok) throw new Error('Network error');

        const data = await response.json();

        // Hide typing indicator
        hideTypingIndicator();

        // Add bot response with slight delay for natural feel
        setTimeout(() => {
            addBotMessage(data);
        }, 300);

    } catch (error) {
        hideTypingIndicator();
        addMessage('❌ Sorry, something went wrong. Please try again later.', 'bot');
        console.error('Chat error:', error);
    }

    isProcessing = false;
    input.focus();
}

function sendQuickMessage(message) {
    document.getElementById('messageInput').value = message;
    sendMessage();
    // Close emoji picker if open
    document.getElementById('emojiPicker').style.display = 'none';
}

// MESSAGE UI

function addMessage(text, type) {
    const container = document.getElementById('messagesContainer');
    const messageDiv = document.createElement('div');
    messageDiv.className = `message ${type}-message`;

    const now = new Date();
    const timeStr = now.toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });

    const icon = type === 'user' ? 'fa-user' : 'fa-robot';

    messageDiv.innerHTML = `
        <div class="message-avatar">
            <i class="fas ${icon}"></i>
        </div>
        <div class="message-content">
            <div class="message-bubble">${formatMessage(text)}</div>
            <span class="message-time">${timeStr}</span>
        </div>
    `;

    container.appendChild(messageDiv);
    scrollToBottom();
}

function addBotMessage(data) {
    const container = document.getElementById('messagesContainer');
    const messageDiv = document.createElement('div');
    messageDiv.className = 'message bot-message';

    const now = new Date();
    const timeStr = now.toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });

    let suggestionsHTML = '';
    if (data.suggestions && data.suggestions.length > 0) {
        suggestionsHTML = '<div class="suggestions">';
        data.suggestions.forEach(s => {
            suggestionsHTML += `<button class="suggestion-btn" onclick="sendQuickMessage('${escapeHtml(s)}')">${escapeHtml(s)}</button>`;
        });
        suggestionsHTML += '</div>';
    }

    // Confidence indicator
    let confidenceClass = data.confidence >= 0.7 ? 'high' : (data.confidence >= 0.3 ? 'medium' : 'low');

    messageDiv.innerHTML = `
        <div class="message-avatar">
            <i class="fas fa-robot"></i>
        </div>
        <div class="message-content">
            <div class="message-bubble">
                ${formatMessage(data.message)}
                ${suggestionsHTML}
            </div>
            <span class="message-time">${timeStr} · ${data.category || 'General'}</span>
        </div>
    `;

    container.appendChild(messageDiv);
    scrollToBottom();
}

function formatMessage(text) {
    if (!text) return '';

    // Convert markdown-like formatting
    let formatted = text
        // Bold: **text**
        .replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>')
        // Italic: *text*
        .replace(/(?<!\*)\*(?!\*)(.*?)(?<!\*)\*(?!\*)/g, '<em>$1</em>')
        // Line breaks
        .replace(/\n/g, '<br>')
        // Lists: lines starting with •
        .replace(/^• (.*)$/gm, '<span style="display:block;padding-left:8px;">• $1</span>')
        // Numbered lists
        .replace(/^(\d+\.) (.*)$/gm, '<span style="display:block;padding-left:8px;">$1 $2</span>');

    // Simple table rendering (| col1 | col2 |)
    if (formatted.includes('|')) {
        const lines = formatted.split('<br>');
        let inTable = false;
        let tableHTML = '';
        let result = [];

        for (let line of lines) {
            if (line.trim().startsWith('|') && line.trim().endsWith('|')) {
                if (line.includes('---')) continue; // Skip separator
                if (!inTable) {
                    tableHTML = '<table style="width:100%;border-collapse:collapse;margin:8px 0;font-size:0.9em;">';
                    inTable = true;
                    // Header row
                    const cells = line.split('|').filter(c => c.trim());
                    tableHTML += '<tr>';
                    cells.forEach(c => {
                        tableHTML += `<th style="padding:6px 10px;border:1px solid var(--border);background:var(--primary-light);text-align:left;">${c.trim()}</th>`;
                    });
                    tableHTML += '</tr>';
                } else {
                    const cells = line.split('|').filter(c => c.trim());
                    tableHTML += '<tr>';
                    cells.forEach(c => {
                        tableHTML += `<td style="padding:6px 10px;border:1px solid var(--border);">${c.trim()}</td>`;
                    });
                    tableHTML += '</tr>';
                }
            } else {
                if (inTable) {
                    tableHTML += '</table>';
                    result.push(tableHTML);
                    inTable = false;
                    tableHTML = '';
                }
                result.push(line);
            }
        }
        if (inTable) {
            tableHTML += '</table>';
            result.push(tableHTML);
        }
        formatted = result.join('<br>');
    }

    return formatted;
}

function escapeHtml(text) {
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML.replace(/'/g, "\\'");
}


// TYPING INDICATOR

function showTypingIndicator() {
    const indicator = document.getElementById('typingIndicator');
    indicator.style.display = 'flex';
    scrollToBottom();
}

function hideTypingIndicator() {
    document.getElementById('typingIndicator').style.display = 'none';
}

// SCROLL

function scrollToBottom() {
    const container = document.getElementById('messagesContainer');
    setTimeout(() => {
        container.scrollTop = container.scrollHeight;
    }, 100);
}

// SIDEBAR

function toggleSidebar() {
    document.getElementById('sidebar').classList.toggle('collapsed');
}

// VOICE INPUT

function initVoiceRecognition() {
    if ('webkitSpeechRecognition' in window || 'SpeechRecognition' in window) {
        const SpeechRecognition = window.SpeechRecognition || window.webkitSpeechRecognition;
        recognition = new SpeechRecognition();
        recognition.continuous = false;
        recognition.interimResults = false;
        recognition.lang = 'en-US';

        recognition.onresult = (event) => {
            const transcript = event.results[0][0].transcript;
            document.getElementById('messageInput').value = transcript;
            stopVoice();
        };

        recognition.onerror = (event) => {
            console.error('Voice error:', event.error);
            stopVoice();
        };

        recognition.onend = () => {
            stopVoice();
        };
    } else {
        // Hide voice button if not supported
        const voiceBtn = document.getElementById('voiceBtn');
        if (voiceBtn) voiceBtn.style.display = 'none';
    }
}

function toggleVoiceInput() {
    if (!recognition) {
        alert('Voice input is not supported in your browser. Please try Chrome.');
        return;
    }

    if (isVoiceActive) {
        recognition.stop();
        stopVoice();
    } else {
        recognition.start();
        isVoiceActive = true;
        const voiceBtn = document.getElementById('voiceBtn');
        voiceBtn.classList.add('active');
        voiceBtn.title = 'Stop listening...';
        document.getElementById('messageInput').placeholder = '🎤 Listening... Speak now!';
    }
}

function stopVoice() {
    isVoiceActive = false;
    const voiceBtn = document.getElementById('voiceBtn');
    if (voiceBtn) {
        voiceBtn.classList.remove('active');
        voiceBtn.title = 'Voice Input';
    }
    document.getElementById('messageInput').placeholder = 'Type your question here...';
}

// ============================================
// EMOJI PICKER
// ============================================
function toggleEmojiPicker() {
    const picker = document.getElementById('emojiPicker');
    picker.style.display = picker.style.display === 'none' ? 'block' : 'none';
}

function addEmoji(emoji) {
    const input = document.getElementById('messageInput');
    input.value += emoji;
    input.focus();
    document.getElementById('emojiPicker').style.display = 'none';
}

// Close emoji picker when clicking outside
document.addEventListener('click', (e) => {
    const picker = document.getElementById('emojiPicker');
    const emojiBtn = document.querySelector('.emoji-btn');
    if (!picker.contains(e.target) && !emojiBtn.contains(e.target)) {
        picker.style.display = 'none';
    }
});

// ============================================
// CLEAR CHAT
// ============================================
function clearChat() {
    if (!confirm('Are you sure you want to clear the chat history?')) return;
    const container = document.getElementById('messagesContainer');
    container.innerHTML = '';

    // Re-add welcome message
    const welcomeHTML = `
        <div class="message bot-message welcome-message">
            <div class="message-avatar">
                <i class="fas fa-robot"></i>
            </div>
            <div class="message-content">
                <div class="message-bubble">
                    <p>👋 <strong>Chat cleared!</strong> How can I help you?</p>
                    <div class="welcome-chips">
                        <span class="chip" onclick="sendQuickMessage('What courses are offered?')">📚 Courses</span>
                        <span class="chip" onclick="sendQuickMessage('What is the fee structure?')">💰 Fees</span>
                        <span class="chip" onclick="sendQuickMessage('What is the admission process?')">📝 Admissions</span>
                        <span class="chip" onclick="sendQuickMessage('What is the placement record?')">🎓 Placements</span>
                    </div>
                </div>
                <span class="message-time">Just now</span>
            </div>
        </div>
    `;
    container.innerHTML = welcomeHTML;
}

// ============================================
// DOWNLOAD CHAT
// ============================================
function downloadChat() {
    const messages = document.querySelectorAll('.message');
    let chatText = '=== Smart College Enquiry Chatbot - Chat History ===\n';
        chatText += `Session: ${SESSION_ID}\n`;
    chatText += `Date: ${new Date().toLocaleString()}\n`;
    chatText += '='.repeat(50) + '\n\n';

    messages.forEach(msg => {
        const isUser = msg.classList.contains('user-message');
        const bubble = msg.querySelector('.message-bubble');
        const time = msg.querySelector('.message-time');
        if (bubble) {
            const sender = isUser ? 'YOU' : 'BOT';
            const text = bubble.textContent.trim();
            const timeText = time ? time.textContent.trim() : '';
            chatText += `[${sender}] (${timeText})\n${text}\n\n`;
        }
    });

    const blob = new Blob([chatText], { type: 'text/plain' });
    const url = URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = `chat_history_${new Date().toISOString().slice(0, 10)}.txt`;
    a.click();
    URL.revokeObjectURL(url);
}

// ============================================
// PENDING QUESTION (from FAQ page)
// ============================================
function checkPendingQuestion() {
    const pending = localStorage.getItem('pendingQuestion');
    if (pending) {
        localStorage.removeItem('pendingQuestion');
        setTimeout(() => {
            sendQuickMessage(pending);
        }, 500);
    }
}
