<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Liste des ressources</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <style>
        body { background-color: #f5f6fa; }
        .page-header { background: linear-gradient(135deg, #4e73df, #224abe); color: #fff; border-radius: .5rem; }
        .table thead th { font-size: .8rem; text-transform: uppercase; letter-spacing: .04em; }
    </style>
</head>
<body>
<div class="container py-5">

    <div class="page-header p-4 mb-4 d-flex justify-content-between align-items-center flex-wrap gap-3">
        <div>
            <h1 class="h3 mb-1"><i class="bi bi-box-seam me-2"></i>Ressources</h1>
            <p class="mb-0 opacity-75">Gestion des ressources de l'organisation</p>
        </div>
        <a href="<c:url value='/resources/save'/>" class="btn btn-light fw-semibold">
            <i class="bi bi-plus-lg me-1"></i>Ajouter une ressource
        </a>
    </div>

    <div class="card shadow-sm mb-4">
        <div class="card-body">
            <form method="get" action="${pageContext.request.contextPath}/resources" class="input-group">
                <span class="input-group-text bg-white"><i class="bi bi-search"></i></span>
                <input type="text" name="id" class="form-control" placeholder="Rechercher par id..." value="${searchId}">
                <button type="submit" class="btn btn-primary">Rechercher</button>
                <c:if test="${not empty searchId}">
                    <a href="<c:url value='/resources'/>" class="btn btn-outline-secondary">Réinitialiser</a>
                </c:if>
            </form>
        </div>
    </div>

    <div class="card shadow-sm">
        <div class="card-body">
            <c:if test="${empty resources}">
                <div class="text-center text-muted py-5">
                    <i class="bi bi-inbox display-4 d-block mb-2"></i>
                    <c:choose>
                        <c:when test="${not empty searchId}">Aucune ressource trouvée pour l'id "<c:out value="${searchId}"/>".</c:when>
                        <c:otherwise>Aucune ressource enregistrée pour le moment.</c:otherwise>
                    </c:choose>
                </div>
            </c:if>

            <c:if test="${not empty resources}">
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead class="table-light">
                        <tr>
                            <th>Id</th>
                            <th>Nom</th>
                            <th>Nature</th>
                            <th>Etat</th>
                            <th class="text-end">Actions</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="resource" items="${resources}">
                            <tr>
                                <td class="fw-semibold"><c:out value="${resource.id}"/></td>
                                <td><c:out value="${resource.nom}"/></td>
                                <td><c:out value="${resource.nature}"/></td>
                                <td>
                                    <c:choose>
                                        <c:when test="${resource.etat}">
                                            <span class="badge rounded-pill bg-success-subtle text-success-emphasis">Disponible</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge rounded-pill bg-secondary-subtle text-secondary-emphasis">Indisponible</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td class="text-end">
                                    <a href="<c:url value='/resources/edit/${resource.id}'/>" class="btn btn-sm btn-outline-primary">
                                        <i class="bi bi-pencil-square"></i>
                                    </a>
                                    <a href="<c:url value='/resources/delete/${resource.id}'/>"
                                       class="btn btn-sm btn-outline-danger"
                                       onclick="return confirm('Supprimer la ressource ${resource.id} ?');">
                                        <i class="bi bi-trash"></i>
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:if>
        </div>
    </div>
</div>
</body>
</html>
