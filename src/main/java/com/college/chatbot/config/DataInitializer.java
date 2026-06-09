package com.college.chatbot.config;

import com.college.chatbot.model.FAQ;
import com.college.chatbot.repository.FAQRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

/**
 * Data Initializer - Populates demo college data on startup
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    @Autowired
    private FAQRepository faqRepository;

    @Override
    public void run(String... args) throws Exception {
        if (faqRepository.count() > 0) {
            logger.info("FAQs already loaded. Skipping initialization.");
            return;
        }

        logger.info("Loading demo college FAQ data...");

        List<FAQ> faqs = Arrays.asList(

            // ==================== ADMISSIONS ====================
            new FAQ("Admissions", "What is the admission process?",
                "📝 **Admission Process at Smart College:**\n\n" +
                "1. **Online Application** – Fill the application form on our website\n" +
                "2. **Entrance Exam** – Appear for the college entrance test (or submit JEE/CET scores)\n" +
                "3. **Merit List** – Check the merit list published on our website\n" +
                "4. **Document Verification** – Visit the college with original documents\n" +
                "5. **Fee Payment** – Pay the admission fees to confirm your seat\n" +
                "6. **Welcome Kit** – Receive your ID card, timetable, and orientation details\n\n" +
                "📅 Admissions open: **June 1 – August 15** every year.",
                "admission,process,apply,application,how to join,enroll,enrollment,register,registration,procedure,steps",
                10),

            new FAQ("Admissions", "What documents are required for admission?",
                "📄 **Documents Required for Admission:**\n\n" +
                "• 10th & 12th Mark Sheets (Original + 3 copies)\n" +
                "• Transfer Certificate (TC)\n" +
                "• Migration Certificate\n" +
                "• Character Certificate\n" +
                "• Entrance Exam Score Card (JEE/CET/College Exam)\n" +
                "• Aadhar Card / ID Proof\n" +
                "• Passport-size Photos (6 copies)\n" +
                "• Category Certificate (if applicable – SC/ST/OBC)\n" +
                "• Income Certificate (for scholarship applicants)\n" +
                "• Medical Fitness Certificate\n" +
                "• Gap Certificate (if applicable)",
                "document,documents,required,needed,papers,certificate,certificates,marksheet,tc,migration,eligibility,requirement",
                8),

            new FAQ("Admissions", "What is the eligibility criteria?",
                "✅ **Eligibility Criteria:**\n\n" +
                "**For B.Tech/B.E.:**\n" +
                "• 10+2 with Physics, Chemistry & Mathematics\n" +
                "• Minimum 60% aggregate (55% for reserved categories)\n" +
                "• Valid JEE Main / State CET score\n\n" +
                "**For BCA/BBA/B.Com:**\n" +
                "• 10+2 from recognized board\n" +
                "• Minimum 50% aggregate\n\n" +
                "**For M.Tech/MBA:**\n" +
                "• Relevant bachelor's degree\n" +
                "• GATE/CAT/MAT score (as applicable)\n" +
                "• Minimum 55% in graduation",
                "eligibility,criteria,eligible,qualification,required marks,percentage,minimum,cutoff,cut off",
                8),

            new FAQ("Admissions", "When do admissions start?",
                "📅 **Admission Schedule:**\n\n" +
                "• **Application Form Available:** June 1\n" +
                "• **Last Date to Apply:** July 31\n" +
                "• **Entrance Exam Date:** First week of August\n" +
                "• **Merit List Publication:** August 10\n" +
                "• **Document Verification:** August 12-20\n" +
                "• **Classes Begin:** September 1\n\n" +
                "⚠️ Dates may vary slightly each year. Check our website for current dates.",
                "admission date,when,start,open,last date,deadline,schedule,timeline,calendar",
                7),

            // ==================== COURSES ====================
            new FAQ("Courses", "What courses are offered?",
                "📚 **Courses Offered at Smart College:**\n\n" +
                "**Undergraduate (UG):**\n" +
                "• B.Tech – CSE, ECE, ME, CE, IT, AI&ML\n" +
                "• BCA (Bachelor of Computer Applications)\n" +
                "• BBA (Bachelor of Business Administration)\n" +
                "• B.Com (Honours)\n" +
                "• B.Sc (Computer Science, Physics, Mathematics)\n\n" +
                "**Postgraduate (PG):**\n" +
                "• M.Tech – CSE, ECE, Data Science\n" +
                "• MBA (Marketing, Finance, HR, IT)\n" +
                "• MCA (Master of Computer Applications)\n" +
                "• M.Sc (Computer Science, Mathematics)\n\n" +
                "**Diploma:**\n" +
                "• Diploma in Computer Science\n" +
                "• Diploma in Mechanical Engineering\n" +
                "• Diploma in Electronics",
                "course,courses,program,programs,offered,available,branch,branches,stream,department,degree,btech,bca,bba,mtech,mba,mca",
                10),

            new FAQ("Courses", "Tell me about B.Tech Computer Science",
                "💻 **B.Tech Computer Science & Engineering (CSE):**\n\n" +
                "• **Duration:** 4 Years (8 Semesters)\n" +
                "• **Seats:** 120\n" +
                "• **Eligibility:** 10+2 with PCM, 60% minimum\n" +
                "• **Annual Fee:** ₹1,20,000\n\n" +
                "**Key Subjects:**\n" +
                "Data Structures, Algorithms, DBMS, Operating Systems, Computer Networks, " +
                "Web Development, Machine Learning, Cloud Computing, Cyber Security\n\n" +
                "**Specializations Available:**\n" +
                "• Artificial Intelligence & Machine Learning\n" +
                "• Data Science\n" +
                "• Cyber Security\n" +
                "• Full Stack Development\n\n" +
                "**Placement Rate:** 95% | **Avg Package:** ₹6.5 LPA",
                "btech,cse,computer science,computer,engineering,cs,it,information technology,coding,programming,software",
                9),

            new FAQ("Courses", "Tell me about MBA program",
                "🎓 **MBA (Master of Business Administration):**\n\n" +
                "• **Duration:** 2 Years (4 Semesters)\n" +
                "• **Seats:** 60\n" +
                "• **Eligibility:** Bachelor's degree with 50% minimum + CAT/MAT/GMAT score\n" +
                "• **Annual Fee:** ₹1,50,000\n\n" +
                "**Specializations:**\n" +
                "• Marketing Management\n" +
                "• Financial Management\n" +
                "• Human Resource Management\n" +
                "• Information Technology Management\n" +
                "• International Business\n\n" +
                "**Highlights:** Industry internships, guest lectures from industry leaders, " +
                "case study methodology, live projects\n\n" +
                "**Placement Rate:** 90% | **Avg Package:** ₹7.2 LPA",
                "mba,management,business,administration,marketing,finance,hr,human resource",
                8),

            new FAQ("Courses", "What is the duration of courses?",
                "⏱️ **Course Duration:**\n\n" +
                "| Course | Duration |\n" +
                "|--------|----------|\n" +
                "| B.Tech | 4 Years |\n" +
                "| BCA | 3 Years |\n" +
                "| BBA | 3 Years |\n" +
                "| B.Com | 3 Years |\n" +
                "| B.Sc | 3 Years |\n" +
                "| M.Tech | 2 Years |\n" +
                "| MBA | 2 Years |\n" +
                "| MCA | 2 Years |\n" +
                "| Diploma | 3 Years |",
                "duration,years,how long,time,period,semester,semesters",
                6),

            // ==================== FEES ====================
            new FAQ("Fees", "What is the fee structure?",
                "💰 **Fee Structure (Annual):**\n\n" +
                "| Course | Annual Fee |\n" +
                "|--------|------------|\n" +
                "| B.Tech | ₹1,20,000 |\n" +
                "| BCA | ₹80,000 |\n" +
                "| BBA | ₹75,000 |\n" +
                "| B.Com | ₹50,000 |\n" +
                "| B.Sc | ₹45,000 |\n" +
                "| M.Tech | ₹1,00,000 |\n" +
                "| MBA | ₹1,50,000 |\n" +
                "| MCA | ₹90,000 |\n" +
                "| Diploma | ₹60,000 |\n\n" +
                "**Additional Charges:**\n" +
                "• Hostel Fee: ₹60,000/year\n" +
                "• Transport Fee: ₹25,000/year\n" +
                "• Exam Fee: ₹5,000/semester\n" +
                "• Library Fee: ₹3,000/year\n\n" +
                "💡 Installment facility available (3 installments per year)",
                "fee,fees,cost,tuition,charges,price,expense,payment,amount,structure,how much,total,annual",
                10),

            new FAQ("Fees", "Is there an installment facility for fees?",
                "📋 **Fee Payment Options:**\n\n" +
                "Yes! We offer flexible payment options:\n\n" +
                "1. **Full Payment** – Pay complete annual fee at once (5% discount)\n" +
                "2. **Semester-wise** – Pay in 2 installments\n" +
                "3. **Quarterly** – Pay in 3 installments\n\n" +
                "**Payment Methods Accepted:**\n" +
                "• Online Payment (NEFT/RTGS/UPI)\n" +
                "• Demand Draft\n" +
                "• Credit/Debit Card\n" +
                "• Education Loan (tie-up with SBI, BOB, HDFC)\n\n" +
                "📞 Contact accounts office: accounts@smartcollege.edu",
                "installment,payment,plan,emi,loan,education loan,bank,pay,how to pay",
                7),

            // ==================== SCHOLARSHIPS ====================
            new FAQ("Scholarships", "What scholarships are available?",
                "🏆 **Scholarships at Smart College:**\n\n" +
                "**1. Merit Scholarship:**\n" +
                "• 90%+ in 12th: 100% tuition waiver\n" +
                "• 85-90%: 50% tuition waiver\n" +
                "• 80-85%: 25% tuition waiver\n\n" +
                "**2. Sports Scholarship:**\n" +
                "• National level: 75% fee waiver\n" +
                "• State level: 50% fee waiver\n\n" +
                "**3. SC/ST/OBC Scholarship:**\n" +
                "• Government scholarship schemes applicable\n" +
                "• Additional 10% concession from college\n\n" +
                "**4. Need-Based Financial Aid:**\n" +
                "• Family income < ₹3 LPA: Up to 80% waiver\n" +
                "• Family income < ₹5 LPA: Up to 40% waiver\n\n" +
                "**5. Alumni Scholarship:**\n" +
                "• ₹25,000/year for top 5 students per department\n\n" +
                "📝 Apply through scholarship portal by July 31",
                "scholarship,scholarships,financial aid,merit,concession,discount,freeship,freeships,waiver,reservation",
                9),

            // ==================== PLACEMENTS ====================
            new FAQ("Placements", "What is the placement record?",
                "🎯 **Placement Highlights (2024-25):**\n\n" +
                "• **Overall Placement Rate:** 92%\n" +
                "• **Highest Package:** ₹24 LPA (Google)\n" +
                "• **Average Package:** ₹6.5 LPA\n" +
                "• **Median Package:** ₹5.2 LPA\n" +
                "• **Students Placed:** 850+ out of 920\n" +
                "• **Recruiting Companies:** 150+\n\n" +
                "**Top Recruiters:**\n" +
                "TCS, Infosys, Wipro, Cognizant, Accenture, Capgemini, Amazon, " +
                "Google, Microsoft, Deloitte, KPMG, EY, Goldman Sachs, JP Morgan\n\n" +
                "**Department-wise Placement:**\n" +
                "• CSE: 95% | Avg: ₹7.8 LPA\n" +
                "• ECE: 88% | Avg: ₹5.5 LPA\n" +
                "• ME: 82% | Avg: ₹4.8 LPA\n" +
                "• MBA: 90% | Avg: ₹7.2 LPA",
                "placement,placements,job,jobs,placed,career,recruit,recruitment,company,companies,package,salary,ctc,lpa,record,statistics",
                10),

            new FAQ("Placements", "Which companies visit for placements?",
                "🏢 **Top Recruiting Companies:**\n\n" +
                "**IT & Software:**\n" +
                "Google, Microsoft, Amazon, TCS, Infosys, Wipro, HCL, Cognizant, " +
                "Accenture, Tech Mahindra, Capgemini, Mindtree, Mphasis\n\n" +
                "**Finance & Consulting:**\n" +
                "Deloitte, KPMG, EY, PwC, Goldman Sachs, JP Morgan, ICICI Bank, HDFC Bank\n\n" +
                "**Core Engineering:**\n" +
                "L&T, Tata Motors, Mahindra, Bosch, Siemens, ABB, Schneider Electric\n\n" +
                "**Startups & Others:**\n" +
                "Flipkart, Zomato, Paytm, PhonePe, Razorpay, BYJU's, Ola\n\n" +
                "📊 150+ companies visit our campus annually",
                "companies,company,recruiters,which company,top recruiters,who recruits,visiting,campus",
                8),

            new FAQ("Placements", "Does the college provide placement training?",
                "📖 **Placement Training & Preparation:**\n\n" +
                "Yes! We have a dedicated **Training & Placement Cell** that provides:\n\n" +
                "**1. Aptitude Training** (from 2nd year)\n" +
                "• Quantitative, Logical Reasoning, Verbal Ability\n\n" +
                "**2. Technical Training:**\n" +
                "• Coding practice (HackerRank, LeetCode)\n" +
                "• Mock coding tests\n" +
                "• Technical interview preparation\n\n" +
                "**3. Soft Skills:**\n" +
                "• Group Discussion practice\n" +
                "• Communication skills workshops\n" +
                "• Resume building & LinkedIn optimization\n\n" +
                "**4. Mock Interviews:**\n" +
                "• HR round simulations\n" +
                "• Technical round mock interviews\n" +
                "• Industry expert sessions\n\n" +
                "**5. Industry Connect:**\n" +
                "• Internship opportunities from 3rd year\n" +
                "• Industry visits & guest lectures\n" +
                "• Hackathons & coding competitions",
                "placement training,preparation,training,aptitude,mock,interview,soft skills,tpc,placement cell,internship",
                7),

            // ==================== HOSTEL ====================
            new FAQ("Hostel", "Does the college have hostel facilities?",
                "🏠 **Hostel Facilities:**\n\n" +
                "Yes! We have separate hostels for boys and girls:\n\n" +
                "**Boys Hostel (3 blocks):**\n" +
                "• Capacity: 500 students\n" +
                "• Room types: Double & Triple sharing\n" +
                "• Fee: ₹60,000/year (Double) | ₹45,000/year (Triple)\n\n" +
                "**Girls Hostel (2 blocks):**\n" +
                "• Capacity: 300 students\n" +
                "• Room types: Double sharing\n" +
                "• Fee: ₹65,000/year\n" +
                "• 24/7 security with CCTV\n\n" +
                "**Amenities:**\n" +
                "• Wi-Fi enabled rooms\n" +
                "• Hot water (24/7)\n" +
                "• Mess (Veg & Non-Veg)\n" +
                "• Common room with TV\n" +
                "• Reading room\n" +
                "• Laundry service\n" +
                "• Indoor games\n" +
                "• Medical facility",
                "hostel,hostels,accommodation,residence,room,rooms,dormitory,dorm,lodging,stay,boarding,mess,food",
                9),

            new FAQ("Hostel", "What is the hostel mess menu?",
                "🍽️ **Hostel Mess Details:**\n\n" +
                "**Meal Timings:**\n" +
                "• Breakfast: 7:30 AM – 9:00 AM\n" +
                "• Lunch: 12:30 PM – 2:00 PM\n" +
                "• Snacks: 5:00 PM – 6:00 PM\n" +
                "• Dinner: 7:30 PM – 9:00 PM\n\n" +
                "**Menu Highlights:**\n" +
                "• Both Veg & Non-Veg options available\n" +
                "• Special meals on Sundays & festivals\n" +
                "• South Indian, North Indian & Chinese variety\n" +
                "• Fruit & juice corner\n\n" +
                "**Mess Fee:** ₹3,500/month (included in hostel fee)\n\n" +
                "⭐ Mess committee includes student representatives",
                "mess,food,menu,meal,breakfast,lunch,dinner,canteen,dining,eat,eating,veg,nonveg",
                6),

            // ==================== FACILITIES ====================
            new FAQ("Facilities", "What facilities does the college have?",
                "🏗️ **Campus Facilities:**\n\n" +
                "**Academic:**\n" +
                "• 50+ Smart Classrooms with projectors\n" +
                "• 15 Advanced Computer Labs (500+ systems)\n" +
                "• Well-equipped Science & Engineering Labs\n" +
                "• Central Library (50,000+ books + digital resources)\n" +
                "• Seminar Halls & Auditorium (1000 capacity)\n\n" +
                "**Technology:**\n" +
                "• High-speed Wi-Fi across campus\n" +
                "• Innovation & Incubation Center\n" +
                "• IoT & AI Lab\n" +
                "• 3D Printing Lab\n\n" +
                "**Sports & Recreation:**\n" +
                "• Cricket, Football, Basketball, Tennis courts\n" +
                "• Indoor Badminton & Table Tennis\n" +
                "• Gymnasium & Yoga center\n" +
                "• Swimming Pool\n\n" +
                "**Others:**\n" +
                "• Medical Center (24/7)\n" +
                "• ATM & Banking services\n" +
                "• Cafeteria & Food Court\n" +
                "• Stationery Shop & Xerox center\n" +
                "• Parking facility",
                "facility,facilities,infrastructure,amenities,lab,labs,library,canteen,sports,wifi,gym,campus,building,classroom,auditorium,resources",
                9),

            new FAQ("Facilities", "Tell me about the library",
                "📚 **Central Library:**\n\n" +
                "• **Collection:** 50,000+ books, 200+ journals\n" +
                "• **Digital Resources:** IEEE, Springer, NPTEL access\n" +
                "• **E-Books:** 10,000+ titles available online\n" +
                "• **Seating Capacity:** 300 students\n" +
                "• **Separate sections:** Reference, Reading, Digital\n\n" +
                "**Timings:**\n" +
                "• Regular: 8:00 AM – 9:00 PM\n" +
                "• Exam period: 8:00 AM – 11:00 PM\n\n" +
                "**Features:**\n" +
                "• OPAC (Online Public Access Catalog)\n" +
                "• Book bank scheme for economically weaker students\n" +
                "• Photocopy & printing services\n" +
                "• Group study rooms",
                "library,book,books,reading,study,reference,journal,digital library,ebook",
                7),

            new FAQ("Facilities", "Does the college have sports facilities?",
                "⚽ **Sports Facilities:**\n\n" +
                "**Outdoor:**\n" +
                "• Cricket Ground (with practice nets)\n" +
                "• Football Ground\n" +
                "• Basketball Court\n" +
                "• Tennis Court\n" +
                "• Volleyball Court\n" +
                "• Athletic Track (400m)\n\n" +
                "**Indoor:**\n" +
                "• Badminton Courts (4)\n" +
                "• Table Tennis (6 tables)\n" +
                "• Chess Room\n" +
                "• Carrom\n\n" +
                "**Fitness:**\n" +
                "• Modern Gymnasium\n" +
                "• Yoga Center\n" +
                "• Swimming Pool (25m)\n\n" +
                "🏆 Our students regularly win at university & state level competitions.\n" +
                "Professional coaches available for cricket, football & athletics.",
                "sports,sport,games,cricket,football,basketball,tennis,gym,swimming,athletics,fitness,yoga",
                7),

            // ==================== TRANSPORT ====================
            new FAQ("Transport", "Does the college provide bus facility?",
                "🚌 **Transport Facility:**\n\n" +
                "Yes! We have a fleet of **25 buses** covering all major routes:\n\n" +
                "**Routes Covered:**\n" +
                "• City Center ↔ College\n" +
                "• Railway Station ↔ College\n" +
                "• North Zone (5 stops)\n" +
                "• South Zone (6 stops)\n" +
                "• East Zone (4 stops)\n" +
                "• West Zone (5 stops)\n\n" +
                "**Timings:**\n" +
                "• Morning Pickup: 7:00 AM – 8:30 AM\n" +
                "• Evening Drop: 4:30 PM – 6:00 PM\n\n" +
                "**Fee:** ₹25,000/year (varies by distance)\n\n" +
                "📞 Transport helpline: +91-9876543215",
                "transport,bus,buses,shuttle,vehicle,conveyance,travel,route,pick,drop,commute",
                7),

            // ==================== CONTACT ====================
            new FAQ("Contact", "What is the college contact information?",
                "📞 **Contact Information:**\n\n" +
                "**Smart College of Engineering & Technology**\n" +
                "123 Knowledge Park, Innovation City\n" +
                "State – 560001\n\n" +
                "📱 **Phone:** +91-80-12345678\n" +
                "📱 **Admissions Helpline:** +91-9876543210\n" +
                "📧 **Email:** info@smartcollege.edu\n" +
                "📧 **Admissions:** admissions@smartcollege.edu\n" +
                "🌐 **Website:** www.smartcollege.edu\n\n" +
                "**Office Hours:**\n" +
                "• Monday - Friday: 9:00 AM – 5:00 PM\n" +
                "• Saturday: 9:00 AM – 1:00 PM\n" +
                "• Sunday: Closed\n\n" +
                "**Social Media:**\n" +
                "📘 Facebook | 🐦 Twitter | 📸 Instagram | 💼 LinkedIn",
                "contact,phone,email,address,location,reach,visit,helpline,number,call,map,direction,where",
                10),

            new FAQ("Contact", "Where is the college located?",
                "📍 **College Location:**\n\n" +
                "**Smart College of Engineering & Technology**\n" +
                "123 Knowledge Park, Innovation City\n" +
                "Near Tech Hub Junction\n" +
                "State – 560001\n\n" +
                "**Landmarks:**\n" +
                "• 2 km from City Railway Station\n" +
                "• 5 km from Bus Terminal\n" +
                "• 15 km from Airport\n" +
                "• Near Innovation Mall\n\n" +
                "**How to Reach:**\n" +
                "🚌 City buses: Route 45, 67, 89 (Stop: Smart College)\n" +
                "🚇 Metro: Innovation City Station (1 km walk)\n" +
                "🚕 Auto/Cab: Available from station/airport\n\n" +
                "🗺️ Google Maps: Search 'Smart College of Engineering'",
                "location,address,where,situated,place,area,city,map,direction,how to reach,landmark,near",
                8),

            // ==================== EXAMS ====================
            new FAQ("Exams", "What is the exam pattern?",
                "📝 **Examination Pattern:**\n\n" +
                "**Internal Assessment (40 marks):**\n" +
                "• 2 Internal Tests: 15 marks each\n" +
                "• Assignments & Projects: 10 marks\n\n" +
                "**External/University Exam (60 marks):**\n" +
                "• Duration: 3 hours\n" +
                "• Conducted at end of each semester\n\n" +
                "**Additional Components:**\n" +
                "• Lab Practicals: Separate practical exams\n" +
                "• Seminar/Presentation: For final year\n" +
                "• Project Viva: For final year\n\n" +
                "**Grading System:** CGPA (10-point scale)\n" +
                "• 9.0+: Outstanding\n" +
                "• 8.0-8.9: Excellent\n" +
                "• 7.0-7.9: Very Good\n" +
                "• 6.0-6.9: Good\n" +
                "• 5.0-5.9: Average\n" +
                "• Below 5.0: Fail",
                "exam,exams,examination,test,pattern,marks,grading,cgpa,internal,external,assessment,practical,viva",
                8),

            // ==================== FACULTY ====================
            new FAQ("Faculty", "Tell me about the faculty",
                "👨‍🏫 **Faculty at Smart College:**\n\n" +
                "• **Total Faculty:** 200+\n" +
                "• **PhD Holders:** 85+\n" +
                "• **Industry Experienced:** 50+\n" +
                "• **Student-Faculty Ratio:** 15:1\n\n" +
                "**Highlights:**\n" +
                "• Faculty from IITs, NITs & top universities\n" +
                "• Regular research publications in international journals\n" +
                "• Industry collaboration & consulting projects\n" +
                "• Faculty Development Programs (FDPs) conducted regularly\n" +
                "• Visiting professors from abroad\n\n" +
                "**Award-Winning Faculty:**\n" +
                "• 5 faculty members with national awards\n" +
                "• 12 patents filed by faculty\n" +
                "• 200+ research papers published annually",
                "faculty,teacher,teachers,professor,professors,staff,instructor,hod,dean,mentor,teaching,qualification",
                8),

            // ==================== EVENTS ====================
            new FAQ("Events", "What events are conducted in the college?",
                "🎉 **College Events:**\n\n" +
                "**Annual Events:**\n" +
                "🎭 **TechFest** (October) – Technical competitions, hackathons, robotics\n" +
                "🎨 **CulturalFest** (February) – Dance, music, drama, art exhibitions\n" +
                "⚽ **SportsMeet** (December) – Inter-college sports tournament\n\n" +
                "**Regular Events:**\n" +
                "• Workshops & Seminars (monthly)\n" +
                "• Guest Lectures by industry experts\n" +
                "• Coding Competitions & Hackathons\n" +
                "• Debate & Quiz Competitions\n" +
                "• IEEE & ACM Student Chapter events\n" +
                "• NSS & Community Service programs\n" +
                "• Entrepreneurship Cell activities\n\n" +
                "**Clubs:**\n" +
                "Coding Club, Robotics Club, Photography Club, Music Band, " +
                "Drama Club, Literary Club, Eco Club, Dance Club",
                "event,events,fest,festival,cultural,technical,seminar,workshop,competition,club,clubs,activity,extracurricular",
                7),

            // ==================== TIMINGS ====================
            new FAQ("Timings", "What are the college timings?",
                "🕐 **College Timings:**\n\n" +
                "**Regular Classes:**\n" +
                "• Monday – Friday: 9:00 AM – 4:30 PM\n" +
                "• Saturday: 9:00 AM – 1:00 PM (optional labs/tutorials)\n" +
                "• Sunday: Holiday\n\n" +
                "**Lecture Duration:** 1 hour per period\n" +
                "**Breaks:**\n" +
                "• Short Break: 10:30 AM – 10:45 AM\n" +
                "• Lunch Break: 12:30 PM – 1:30 PM\n" +
                "• Tea Break: 3:00 PM – 3:15 PM\n\n" +
                "**Office Timings:**\n" +
                "• 9:00 AM – 5:00 PM (Mon-Fri)\n" +
                "• 9:00 AM – 1:00 PM (Saturday)\n\n" +
                "**Library:** 8:00 AM – 9:00 PM",
                "timing,time,hours,schedule,when,open,close,working,class,period,break,lunch",
                7),

            // ==================== ABOUT ====================
            new FAQ("About", "Tell me about the college",
                "🏛️ **About Smart College of Engineering & Technology:**\n\n" +
                "**Established:** 2005\n" +
                "**Accreditation:** NAAC 'A' Grade | NBA Accredited\n" +
                "**Affiliation:** State Technological University\n" +
                "**Campus:** 50-acre green campus\n\n" +
                "**Vision:** To be a globally recognized institution fostering innovation, " +
                "excellence, and ethical leadership in engineering and technology education.\n\n" +
                "**Mission:**\n" +
                "• Provide quality education with industry-relevant curriculum\n" +
                "• Foster research, innovation & entrepreneurship\n" +
                "• Develop socially responsible professionals\n" +
                "• Build strong industry-academia partnerships\n\n" +
                "**Achievements:**\n" +
                "• Ranked in Top 100 Engineering Colleges (NIRF)\n" +
                "• 15,000+ successful alumni worldwide\n" +
                "• 200+ research publications annually\n" +
                "• 50+ MoUs with industries & universities",
                "about,college,institution,university,history,established,founded,accreditation,ranking,vision,mission,overview",
                9),

            new FAQ("About", "What is the college ranking?",
                "🏅 **College Rankings & Accreditations:**\n\n" +
                "**National Rankings:**\n" +
                "• NIRF Ranking: Top 100 Engineering Colleges\n" +
                "• India Today: Among Top 75 Private Engineering Colleges\n" +
                "• Outlook: Top 50 in State\n\n" +
                "**Accreditations:**\n" +
                "• NAAC: 'A' Grade (3.2/4.0 CGPA)\n" +
                "• NBA: CSE, ECE, ME departments accredited\n" +
                "• UGC: Recognized under Section 2(f)\n" +
                "• AICTE: Approved\n\n" +
                "**Certifications:**\n" +
                "• ISO 9001:2015 Certified\n" +
                "• Green Campus Certification\n" +
                "• Best Placement College Award (2024)",
                "ranking,rank,accreditation,naac,nba,nirf,grade,rating,best,top",
                8)
        );

        faqRepository.saveAll(faqs);
        logger.info("Successfully loaded {} FAQs", faqs.size());
    }
}
