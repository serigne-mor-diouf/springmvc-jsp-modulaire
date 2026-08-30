<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title><c:out value="${editMode ? 'Modifier' : 'Ajouter'}"/> une ressource</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <style>
        body {
            min-height: 100vh;
            background: linear-gradient(135deg, #4e73df, #224abe);
            display: flex;
            align-items: center;
        }
        .form-card { border: none; border-radius: 1rem; }
        .form-check-input:checked { background-color: #224abe; border-color: #224abe; }
    </style>
</head>
<body>
<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-5">
            <div class="card form-card shadow-lg">
                <div class="card-body p-4 p-md-5">
                    <h1 class="h4 mb-1">
                        <c:choose>
                            <c:when test="${editMode}">Modifier la ressource</c:when>
                            <c:otherwise>Nouvelle ressource</c:otherwise>
                        </c:choose>
                    </h1>
                    <p class="text-muted mb-4">Renseignez les informations de la ressource.</p>

                    <form:form method="post" action="${pageContext.request.contextPath}/resources/save" modelAttribute="resource">
                        <div class="form-floating mb-3">
                            <form:input path="id" cssClass="form-control" id="idInput" placeholder="Id" readonly="${editMode}"/>
                            <label for="idInput">Id</label>
                        </div>
                        <div class="form-floating mb-3">
                            <form:input path="nom" cssClass="form-control" id="nomInput" placeholder="Nom"/>
                            <label for="nomInput">Nom</label>
                        </div>
                        <div class="form-floating mb-3">
                            <form:input path="nature" cssClass="form-control" id="natureInput" placeholder="Nature"/>
                            <label for="natureInput">Nature</label>
                        </div>
                        <div class="form-check form-switch mb-4">
                            <form:checkbox path="etat" cssClass="form-check-input" id="etatInput"/>
                            <label class="form-check-label" for="etatInput">Ressource disponible</label>
                        </div>
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-primary btn-lg">
                                <i class="bi bi-check-lg me-1"></i>Enregistrer
                            </button>
                            <a href="<c:url value='/resources'/>" class="btn btn-link text-muted">Annuler</a>
                        </div>
                    </form:form>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
