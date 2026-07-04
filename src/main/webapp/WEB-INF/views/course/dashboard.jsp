<%@ taglib prefix="c" uri="jakarta.tags.core"  %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>IBM SkillsBuild Companion</title>
    <link rel="stylesheet" href="<c:url value='/css/styles.css'/>">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css">
    <script src="<c:url value='/js/Achievements.js'/>"></script>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="/">IBM Companion</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav me-auto">
                <li class="nav-item"><a class="nav-link" href="/">Home</a></li>
                <li class="nav-item"><a class="nav-link" href="/enrolled">Enrolled</a></li>
                <li class="nav-item"><a class="nav-link" href="#">Completed</a></li>
                <li class="nav-item"><a class="nav-link" href="/leaderboard">Leaderboard</a></li>
                <li class="nav-item"><a class="nav-link" href="/achievements">Achievements</a></li>
            </ul>
            <form:form action="/courses" class="d-flex me-3" method="get">
                <input class="form-control me-2" type="search" placeholder="Search" value="${search}" name="search">
                <button class="btn btn-outline-light" type="submit"><i class="bi bi-search"></i></button>
                <div class="dropdown ms-2">
                    <button class="btn btn-outline-light dropdown-toggle" type="button" id="filterDropdown" data-bs-toggle="dropdown">
                        <i class="bi bi-funnel"></i>
                    </button>
                    <ul class="dropdown-menu dropdown-menu-end">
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
                <li class="nav-item"><a class="nav-link" href="/profile">Profile</a></li>
                <li class="nav-item"><a class="nav-link" href="/login">Login</a></li>
            </ul>
        </div>
    </div>
</nav>
<div class="d-flex justify-content-center mt-4">
    <h2>Popular Courses:</h2>
</div>
<div class="container mt-4">
    <div class="row">
        <c:forEach var="popular" items="${popularCourses}">
            <div class="col-md-4 mb-4">
                <div class="card">
                    <img src="<c:url value='/images/IBMimgs/${popular.imgUrl}'/>" class="card-img-top" alt="Image">
                    <div class="card-body">
                        <h5 class="card-title d-flex align-items-center">
                                ${popular.name}
                            <span class="ms-2">
                                <c:set var="rating" value="${popular.rating}" />
                                <c:forEach var="i" begin="1" end="5">
                                    <i class="bi <c:choose>
                                        <c:when test="${i <= rating}">bi-star-fill</c:when>
                                        <c:when test="${i > rating && i <= rating + 0.5}">bi-star-half</c:when>
                                        <c:otherwise>bi-star</c:otherwise>
                                    </c:choose> text-warning"></i>
                                </c:forEach>
                            </span>
                        </h5>

                        <p class="card-text">${popular.description}</p>

                        <div class="d-flex justify-content-between">
                            <form:form action="/start/${fn:escapeXml(popular.name)}" method="post">
                                <button type="submit" class="btn btn-primary start-course-btn" data-course-name="${fn:escapeXml(popular.name)}">
                                    Start
                                </button>
                            </form:form>

                            <a href="/course/${popular.name}/comments" class="btn btn-secondary">View Comments</a>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>

<div class="d-flex justify-content-center mt-4">
    <h2>Available Courses:</h2>
</div>

<div class="container mt-4">
    <c:if test="${empty items}">
        <div class="col-12">
            <div class="alert alert-warning">No courses available at the moment.</div>
        </div>
    </c:if>
</div>

<div class="container mt-4">
    <div class="row">
        <c:forEach var="item" items="${items}">
            <div class="col-md-4 mb-4">
                <div class="card">
                    <img src="<c:url value='/images/IBMimgs/${item.imgUrl}'/>" class="card-img-top" alt="Image">
                    <div class="card-body">
                        <h5 class="card-title d-flex align-items-center">
                                ${item.name}
                            <span class="ms-2">
                                <c:set var="rating" value="${item.rating}" />
                                <c:forEach var="i" begin="1" end="5">
                                    <i class="bi <c:choose>
                                        <c:when test="${i <= rating}">bi-star-fill</c:when>
                                        <c:when test="${i > rating && i <= rating + 0.5}">bi-star-half</c:when>
                                        <c:otherwise>bi-star</c:otherwise>
                                    </c:choose> text-warning"></i>
                                </c:forEach>
                            </span>
                        </h5>

                        <p class="card-text">${item.description}</p>
                        <!-- Progress Bar Based on Remaining Time -->
                        <div class="progress mt-3" style="margin-bottom: 7px;">
                            <div class="progress-bar" role="progressbar" style="width: ${item.progress}%;" aria-valuenow="${item.progress}" aria-valuemin="0" aria-valuemax="100">
                                    ${item.progress}
                            </div>
                        </div>
                        <div class="d-flex justify-content-between">
                            <form:form action="/start/${fn:escapeXml(item.name)}" method="post">
                                <button type="submit" class="btn btn-primary start-course-btn" data-course-name="${fn:escapeXml(item.name)}">
                                    Start
                                </button>
                            </form:form>

                            <a href="/course/${item.name}/comments" class="btn btn-secondary">View Comments</a>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
    document.querySelectorAll('.filter-option').forEach(item => {
        item.addEventListener('click', function(event) {
            event.preventDefault();
            document.getElementById('difficultyInput').value = this.getAttribute('data-value');
            document.querySelector('form').submit();
        });
    });
</script>

</body>
</html>
