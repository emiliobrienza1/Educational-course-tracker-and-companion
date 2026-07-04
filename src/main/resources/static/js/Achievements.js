document.addEventListener("DOMContentLoaded", () => {
    // Track achievements to avoid duplicate API calls
    let completedAchievements =   {};

    let sessionStartTime = Date.now();
    function markAchievementCompleted(achievementId, name) {
        if (completedAchievements[achievementId]) return; // Prevent duplicate requests

        fetch(`/complete/${achievementId}`, {
            method: "POST",
            credentials: "include"
        })
            .then(response => response.text())
            .then(message => {
                if (message.includes("Achievement completed")) {
                    completedAchievements[achievementId] = true;
                    localStorage.setItem("completedAchievements", JSON.stringify(completedAchievements));
                    showPopup(`Achievement Unlocked: ${name}`);
                }
            })
            .catch(error => console.error("Error:", error));
    }

    function showPopup(message) {
        let popup = document.createElement("div");
        popup.classList.add("achievement-popup");

        // Set a default image for all popups
        let img = document.createElement("img");
        img.src = "/images/AchievementImgs/achievement.jpeg";
        img.alt = "Achievement";
        img.style.width = "50px";
        img.style.height = "50px";
        img.style.marginRight = "10px";

        let text = document.createElement("span");
        text.innerText = message;

        popup.appendChild(img);
        popup.appendChild(text);

        document.body.appendChild(popup);

        setTimeout(() => popup.remove(), 10000);
    }
    let style = document.createElement("style");
    style.innerHTML = `
        .achievement-popup {
            position: fixed;
            bottom: 20px;
            right: 20px;
            background: rgba(0, 0, 0, 0.8);
            color: white;
            padding: 10px 15px;
            border-radius: 5px;
            display: flex;
            align-items: center;
            box-shadow: 0px 0px 10px rgba(0,0,0,0.5);
            animation: fadeIn 0.5s ease-in-out;
            z-index: 1000;
        }
        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(10px); }
            to { opacity: 1; transform: translateY(0); }
        }
    `;document.head.appendChild(style);
    //  event listeners
    document.querySelectorAll(".start-course-btn").forEach(button => {
        button.addEventListener("click", async () => {
            // First achievement for starting a course
            markAchievementCompleted(1, "Baby Steps 👣");

            try {
                const response = await fetch("/getenrolled", {
                    method: "GET",
                    headers: {
                        "Content-Type": "application/json",
                    },
                });



                const data = await response.json();

                // Ensure enrolledCourses is present and is an integer
                if (!data.hasOwnProperty("enrolledCourses") || typeof data.enrolledCourses !== "number") {
                    throw new Error("Invalid response format: 'enrolledCourses' missing or not an integer");
                }

                let enrolledCourses = data.enrolledCourses || 0;

                // Achievement for enrolling in 5 or more courses
                if (enrolledCourses >= 5) {
                    markAchievementCompleted(2, "Can't Decide? 🤔");
                }

                // Achievement for enrolling in many courses quickly (within 5 minutes)
                if (enrolledCourses >= 5 && (Date.now() - sessionStartTime) <= 5 * 60 * 1000) {
                    markAchievementCompleted(8, "oops!, Wrong Course 📚");
                }

                // Achievement for enrolling in 11 or more courses
                if (enrolledCourses >= 11) {
                    markAchievementCompleted(5, "Jack of All... 🤡");
                }
            } catch (error) {
                console.error("Error fetching enrolled courses:", error);
            }
        });
    });

    document.querySelectorAll(".complete-course-button").forEach(button => {
        button.addEventListener("click", () => {
            markAchievementCompleted(3, "Bang! Bang! Who's next? 🎯"); // Complete a course
        });
    });

    // Track time-based achievements


    // Procrastination Champ Achievement Timer
    const procrastinationTimer = setTimeout(() => {
        // Only mark achievement if not already completed
        if (!completedAchievements[11]) {
            markAchievementCompleted(11, "Procrastination Champ 🏆");
        }
    }, 600000); // 10 minutes (600,000 milliseconds)

    if (sessionStartTime % 86400000 < 10800000) { // Midnight - 3 AM
        markAchievementCompleted(10, "Night Crawler 🌜");
    }

    const speedDemonTimer = setInterval(() => {
        const elapsedSeconds = (Date.now() - sessionStartTime) / 1000;

        // Check if achievement is not completed and still within time window
        if (!completedAchievements[7] && elapsedSeconds < 30 && completedAchievements[7]) {
            markAchievementCompleted(7, "Locked In Speed Demon ⚡");
        }
        // Disable the timer if 30 seconds have passed
        else if (elapsedSeconds >= 30) {
            clearInterval(speedDemonTimer);
        }
    }, 5000);
});
