package com.example.ibm_companion;

import com.example.ibm_companion.model.Achievement;
import com.example.ibm_companion.model.Course;
import com.example.ibm_companion.repository.AchievementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@SpringBootApplication
public class IbmCompanionApplication implements CommandLineRunner {
	@Autowired
	private AchievementRepository achievementRepository;

	public static List<Achievement> achievements = new ArrayList<>();


	public static List<Course> courses = new ArrayList<>();

	public static void main(String[] args) {
		SpringApplication.run(IbmCompanionApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Course AI= new Course("Artificial Intelligence","https://students.yourlearning.ibm.com/recommended/aoi/TECHNICAL_SKILLS/AI_-ARTIFICIAL_INTELLIGENCE-?utm_source=skillsbuild.org" ,"You've probably heard about the artificial intelligence and machine learning algorithms that power your favorite apps with data science and deep learning techniques. But how much do you really know about how AI works or how it's changing the world around us? Learn the basics of this technology, which has the potential to change every single job in the near future, and start building your skills with these free courses");
		Course BC = new Course("BlockChain", "https://students.yourlearning.ibm.com/recommended/aoi/TECHNICAL_SKILLS/BLOCKCHAIN?utm_source=skillsbuild.org","Ever heard of Bitcoin? Well, blockchain is the technology that makes Bitcoin possible. It's a super fast-growing technology that has huge potential to change how all of our data and transactions are stored. Learn about blockchain and how it might impact your life in the near future with these free courses and resources.");
		Course CC = new Course("Cloud Computing","https://students.yourlearning.ibm.com/recommended/aoi/TECHNICAL_SKILLS/CLOUD_COMPUTING?utm_source=skillsbuild.org","You know how a lot of the stuff on your phone isn’t actually on your phone? That’s right—all those photos and Spotify playlists are actually on the “cloud”. But what, exactly, is the cloud? Explore our cloud computing courses and deepen your understanding of this massive, mysterious library in the sky that powers so much of our world.");
		Course CS = new Course("Cybersecurity","https://students.yourlearning.ibm.com/recommended/aoi/TECHNICAL_SKILLS/CYBERSECURITY?utm_source=skillsbuild.org","We're connected to the internet constantly. And every online interaction creates information. But what happens to it? How do we know that the personal information stored on our devices is safe? How do huge companies that are collecting our information protect it? Learn the basics of cybersecurity and why it's such a growing career field, while building skills and insights into the world of digital security.");
		Course DS = new Course("Data Science", "https://students.yourlearning.ibm.com/recommended/aoi/TECHNICAL_SKILLS/DATA_SCIENCE_101?utm_source=skillsbuild.org","Over five billion people around the world are online these days. And we're all creating tons of data every time we do a google search or open an app. But what happens to that data? How do companies make use of it to grow their business? What do you need to know to be a more informed consumer? Explore these questions and get answers in our free data science courses.");
		Course ET = new Course("Emerging Technologies","https://students.yourlearning.ibm.com/recommended/aoi/TECHNICAL_SKILLS/EMERGING_TECH_INTRO?utm_source=skillsbuild.org","Curious about tech but not sure where to focus? Start with Explore Emerging Tech which provides an introduction to six emerging technologies powering today's jobs: AI, blockchain, cloud computing, cybersecurity, data and analytics, and the Internet of Things (IoT). Follow up with the Open Source Origin Stories course where you can dive into an interactive lesson about hybrid cloud computing, AI ethics, and open source technologies, all while you earn a badge.  You'll learn a little about each—like foundational concepts, terminology, and applications. Then you can decide where you want to go deeper.");
		Course EC = new Course("Enterpise Computing","https://students.yourlearning.ibm.com/recommended/aoi/TECHNICAL_SKILLS/ENTERPRISE_COMPUTING?utm_source=skillsbuild.org","Behind the scenes, enterprise computing makes it possible for us to make credit card payments, take out money from ATMs, check our bank balances on our phones, trade on the stock market, and book flights or shop online. If you have an interest in technology and creating solutions to real-world problems, exploring enterprise computing could be a great option for you.");
		Course IS = new Course("IT Support","https://students.yourlearning.ibm.com/activity/PLAN-189E4B1AF551?utm_source=skillsbuild.org","With over 14 billion devices connected to the internet – from computers and tablets to servers and routers - there’s a critical need to keep them working every day. Who gets the call when they suddenly stop working? Here on IBM SkillsBuild, you will learn about the technicians who take that call. Through these IT support courses you will start building the skills they use to troubleshoot and fix all kinds of issues technology devices might have.");
		Course QC = new Course("Quantum Computing","https://students.yourlearning.ibm.com/recommended/aoi/TECHNICAL_SKILLS/QUANTUM_COMPUTING?utm_source=skillsbuild.org","Quantum computing uses quantum mechanics to solve really complex problems—the types of problems today's supercomputers can't handle. It has the potential to lead to major breakthroughs in fields like medicine and finance, allowing us to diagnose illnesses sooner or live better in retirement. Deepen your understanding of this revolutionary field with our free course and resources.");
		Course UD = new Course("UX Design","https://students.yourlearning.ibm.com/activity/PLAN-44E67AF54225?utm_source=skillsbuild.org","In a world where digital experiences matter, UX designers play a crucial role. With millions relying on apps and websites every day, UX design ensures these interactions are enjoyable for users. In these courses, you’ll dive into the art of UX design, learning the skills needed to create user-friendly and visually appealing digital products.");
		Course WD = new Course("Web Development","https://students.yourlearning.ibm.com/activity/PLAN-43A030B97485?utm_source=skillsbuild.org","There are almost 2 billion websites live on the internet today. Who builds all these sites and how do they do it? What are the skills they use to create them? Learn the basics of web development and explore career paths in the field, while building valuable skills that will help you build websites.");
		//add image paths
		AI.setImgUrl("AI-00.webp");
		BC.setImgUrl("Blockchain-00.webp");
		CC.setImgUrl("CloudComputing-00.webp");
		CS.setImgUrl("Cybersecurity-00.webp");
		DS.setImgUrl("DataScience-00.webp");
		ET.setImgUrl("EmergingTech-00.webp");
		EC.setImgUrl("Enterprisecomputing.webp");
		IS.setImgUrl("Information-Technology-Fundamentals.webp");
		QC.setImgUrl("QuantumComputing-00.webp");
		UD.setImgUrl("UX_Design.webp");
		WD.setImgUrl("Web_Development.webp");
		AI.setDuration(5);  // Duration: 120 minutes (2 hours)
		BC.setDuration(90);   // Duration: 90 minutes (1.5 hours)
		CC.setDuration(100);  // Duration: 100 minutes (1 hour 40 minutes)
		CS.setDuration(80);   // Duration: 80 minutes (1 hour 20 minutes)
		DS.setDuration(110);  // Duration: 110 minutes (1 hour 50 minutes)
		ET.setDuration(120);  // Duration: 120 minutes (2 hours)
		EC.setDuration(95);   // Duration: 95 minutes (1 hour 35 minutes)
		IS.setDuration(60);   // Duration: 60 minutes (1 hour)
		QC.setDuration(130);  // Duration: 130 minutes (2 hours 10 minutes)
		UD.setDuration(100);  // Duration: 100 minutes (1 hour 40 minutes)
		WD.setDuration(120);  // Duration: 120 minutes (2 hours)

		// adding difficulty for filters
		AI.setDifficulty(4);
		BC.setDifficulty(4);
		CC.setDifficulty(5);
		CS.setDifficulty(3);
		DS.setDifficulty(3);
		ET.setDifficulty(3);
		EC.setDifficulty(3);
		IS.setDifficulty(2);
		QC.setDifficulty(2);
		UD.setDifficulty(2);
		WD.setDifficulty(2);


		// add to courses
		Collections.addAll(courses,AI,BC,CC,CS,DS,ET,EC,IS,QC,UD,WD);
		//courseRepository.saveAll(courses);
		//going to use the database to store only courses the user enrols in, and keep the static list universal
		Achievement ac1 = new Achievement(1, "Baby Steps 👣","Start a course");
		Achievement ac2 = new Achievement(2, "Can't Decide? 🤔","Start at least 5 courses");
		Achievement ac3 = new Achievement(3, "Bang! Bang! Who's next? 🎯","Complete at least 1 course");
		Achievement ac4 = new Achievement(4, "Scholar 🎓","Complete at least 5 courses");
		Achievement ac5 = new Achievement(5, "Jack of All... 🤡","Start every available course");
		Achievement ac6 = new Achievement(6, "Where's my internship? 🎆","Complete every available course");
		// time based
		Achievement ac7 = new Achievement(7, "Locked In Speed Demon ⚡","Start a course within 30 seconds of opening the page");
		Achievement ac8 = new Achievement(8, "oops!, Wrong Course 📚","Open 5 different courses within 5 minutes");
		Achievement ac9 = new Achievement(9, "Binge Learner 🎓","Complete 3 courses in one session without closing the browser");
		Achievement ac10 = new Achievement(10, "Night Crawler 🌜","Open a course between midnight and 3am");
		Achievement ac11 = new Achievement(11, "Procastination Champ 🏆","Start a course without interacting for 10 minutes");

		Collections.addAll(achievements,ac1,ac2,ac3,ac4,ac5,ac6,ac7,ac8,ac9,ac10,ac11);

	}
}
