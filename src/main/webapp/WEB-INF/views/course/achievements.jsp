
<%@ taglib prefix="c" uri="jakarta.tags.core"  %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>IBM SkillsBuild Companion</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css'/>">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"> <!--bootstrap css-->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css">  <!--bootstrap icons-->
    <script src="<c:url value='/js/Achievements.js'/>"></script>

</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="/">IBM Companion</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav me-auto">
                <li class="nav-item">
                    <a class="nav-link" href="/">Home</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="/enrolled">Enrolled</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="#">Completed</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="/achievements">Achievements</a>
                </li>
            </ul>
            <!-- Search bar added here -->
            <form:form action="/courses" class="d-flex me-3" method="get">
                <input class="form-control me-2" type="search" placeholder="Search" value="${search}" name="search" aria-label="Search">
                <button class="btn btn-outline-light" type="submit">
                    <i class="bi bi-search"></i>
                </button>
                <%--                filter by difficulty--%>
                <div class="dropdown ms-2">
                    <button class="btn btn-outline-light dropdown-toggle" type="button" id="filterDropdown" data-bs-toggle="dropdown" aria-expanded="false">
                        <i class="bi bi-funnel"></i> <!-- Bootstrap Filter Icon -->
                    </button>
                    <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="filterDropdown">
                        <li><a class="dropdown-item filter-option" href="#" data-value="">All Difficulties</a></li>
                        <li><a class="dropdown-item filter-option" href="#" data-value="5">5</a></li>
                        <li><a class="dropdown-item filter-option" href="#" data-value="4">4</a></li>
                        <li><a class="dropdown-item filter-option" href="#" data-value="3">3</a></li>
                        <li><a class="dropdown-item filter-option" href="#" data-value="2">2</a></li>
                        <li><a class="dropdown-item filter-option" href="#" data-value="1">1</a></li>
                    </ul>
                    <input type="hidden" name="difficulty" id="difficultyInput">
                </div>

            </form:form>
            <ul class="navbar-nav">
                <li class="nav-item">
                    <a class="nav-link" href="/profile">Profile</a>
                </li>
            </ul>
            <ul class="navbar-nav">
                <li class="nav-item">
                    <a class="nav-link" href="/login">Login</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<div class="d-flex justify-content-center" style="margin-top: 15px">


    <h2>Achievements</h2>
</div>
<div class="container mt-4">
    <c:if test="${empty items}">
        <!-- Show this div if no items are available -->
        <div class="col-12">
            <div class="alert alert-warning" role="alert">
                No Achievements
            </div>
        </div>
    </c:if>
</div>
<%--main--%>
<div class="container mt-4">
    <div class="row">
        <!-- First loop: Show completed achievements -->
        <c:forEach var="completedAchievement" items="${completed}">
            <div class="col-md-4 mb-4" data-id="${completedAchievement.achievementId}">
                <div class="card" style="max-width: 30rem; max-height: 23rem;">
                    <img src="<c:url value='/images/AchievementImgs/achievement2.jpeg'/>"
                         class="card-img-top"
                         alt="Completed Achievement"
                         style="height: 150px; width: 150px; object-fit: cover; margin: 0 auto; padding-top: 10px;">
                    <div class="card-body p-2">
                        <!-- Center align the title and message -->
                        <h5 class="card-title fs-6 mb-1 text-center">${completedAchievement.achievementName}</h5>
                        <p class="card-text small mb-1 text-center">${completedAchievement.achievementMsg}</p>

                        <!-- Progress bar with 100% width and green color -->
                        <div class="mt-1 mb-1">
                            <div class="progress" style="height: 15px;">
                                <div class="progress-bar bg-success"
                                     role="progressbar"
                                     style="width: 100%;"
                                     aria-valuenow="100"
                                     aria-valuemin="0"
                                     aria-valuemax="100">
                                    <span style="font-size: 0.7rem;">100%</span>
                                </div>
                            </div>
                        </div>

                        <!-- Completed status with center alignment -->
                        <div class="d-flex justify-content-center">
                            <p class="card-text text-success small mb-0">
                                <i class="bi bi-trophy-fill me-1"></i>Completed!
                            </p>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>

        <!-- Second loop: Show only incomplete achievements (not in completed list) -->
        <c:forEach var="item" items="${items}">
            <!-- Check if this achievement is NOT in the completed list -->
            <c:set var="isCompleted" value="false"/>
            <c:forEach var="completedAchievement" items="${completed}">
                <c:if test="${item.achievementId == completedAchievement.achievementId}">
                    <c:set var="isCompleted" value="true"/>
                </c:if>
            </c:forEach>

            <c:if test="${!isCompleted}">
                <div class="col-md-4 mb-4" data-id="${item.achievementId}">
                    <div class="card opacity-50" style="max-width: 30rem; max-height: 23rem;">
                        <img src="<c:url value='/images/AchievementImgs/achievement.jpeg'/>"
                             class="card-img-top"
                             alt="Locked Achievement"
                             style="height: 150px; width: 150px; object-fit: cover; margin: 0 auto; padding-top: 10px;">
                        <div class="card-body p-2">
                            <h5 class="card-title fs-6 mb-1">${item.achievementName}</h5>
                            <p class="card-text small mb-1">Hint: ${item.achievementMsg}</p>

                            <div class="mt-1 mb-1">
                                <div class="progress" style="height: 15px;">
                                    <div class="progress-bar bg-secondary"
                                         role="progressbar"
                                         style="width: ${item.achievementProgress}%;"
                                         aria-valuenow="${item.achievementProgress}"
                                         aria-valuemin="0"
                                         aria-valuemax="100">
                                        <span style="font-size: 0.7rem;">${item.achievementProgress}%</span>
                                    </div>
                                </div>
                            </div>

                            <div class="d-flex justify-content-center">
                                <p class="card-text text-muted small mb-0">
                                    <i class="bi bi-hourglass-split me-1"></i>In Progress
                                </p>
                            </div>
                        </div>
                    </div>
                </div>
            </c:if>
        </c:forEach>
    </div>
</div>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
    document.querySelectorAll('.filter-option').forEach(item => {
        item.addEventListener('click', function(event) {
            event.preventDefault();
            document.getElementById('difficultyInput').value = this.getAttribute('data-value');
            document.querySelector('form').submit(); // Auto-submit form when selecting a filter
        });
    });
</script>
</body>
</html>