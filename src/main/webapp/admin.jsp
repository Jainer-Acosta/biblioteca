<%-- 
    Document   : admin
    Created on : 21/04/2026, 1:10:30 p. m.
    Author     : Jainer Acosta
--%>

<%
Boolean admin = (Boolean) session.getAttribute("admin");

if(admin == null || !admin){
    response.sendRedirect("admin_login.jsp");
    return;
}
%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Biblioteca</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">
    <div class="d-flex justify-content-end mb-3">
    <a href="/Library/CerrarSesionServlet" class="btn btn-danger">Cerrar sesión</a>
    </div>  

    <div id="alertContainer" class="position-fixed top-0 end-0 p-3" style="z-index:9999;"></div>
    
<div class="container mt-4">

    <h1 class="text-center mb-4">⚙️ Panel Administrador</h1>

    <!-- NAV -->
    
    <!-- NAV -->
    <ul class="nav nav-tabs mb-4">
        <!-- DASHBOARD -->
        <div class="row mb-4">

            <div class="col-md-4 mb-3">
                <div class="card shadow border-0">
                    <div class="card-body text-center">
                        <h5>📚 Libros Totales</h5>
                        <h2 id="totalBooks">0</h2>
                    </div>
                </div>
            </div>

            <div class="col-md-4 mb-3">
                <div class="card shadow border-0">
                    <div class="card-body text-center">
                        <h5>📕 Libros prestados</h5>
                        <h2 id="borrowedBooks">0</h2>
                    </div>
                </div>
            </div>

            <div class="col-md-4 mb-3">
                <div class="card shadow border-0">
                    <div class="card-body text-center">
                        <h5>Libros devueltos</h5>
                        <h2 id="returnedBooks">0</h2>
                    </div>
                </div>
            </div>

            <div class="col-md-4 mb-3">
                <div class="card shadow border-0">
                    <div class="card-body text-center">
                        <h5>👤 Usuarios</h5>
                        <h2 id="totalUsers">0</h2>
                    </div>
                </div>
            </div>

            <div class="col-md-4 mb-3">
                <div class="card shadow border-0">
                    <div class="card-body text-center">
                        <h5>🔄 Usuarios con préstamos</h5>
                        <h2 id="usersWithLoans">0</h2>
                    </div>
                </div>
            </div>

            <div class="col-md-4 mb-3">
                <div class="card shadow border-0">
                    <div class="card-body text-center">
                        <h5>✍️ Autores</h5>
                        <h2 id="totalAuthors">0</h2>
                    </div>
                </div>
            </div>

        </div>
    </ul>
    
    
    
    
    <ul class="nav nav-tabs mb-4">
        <li class="nav-item"><button class="nav-link active" onclick="showTab('books')">Libros</button></li>
        <li class="nav-item"><button class="nav-link" onclick="showTab('users')">Usuarios</button></li>
        <li class="nav-item"><button class="nav-link" onclick="showTab('authors')">Autores</button></li>
        <li class="nav-item"><button class="nav-link" onclick="showTab('loans')">Préstamos</button></li>
    </ul>

    <!--LIBROS -->
    <div id="booksTab">
        <h4>Libros</h4>
        <table class="table table-bordered">
            <thead><tr><th>ID</th><th>Título</th><th>Autor</th><th>Estado</th><th>Acción</th></tr></thead>
            <tbody id="booksTable"></tbody>
        </table>
    </div>

    <!--USERS -->
    <div id="usersTab" style="display:none;">
        <h4>Usuarios</h4>
        <table class="table table-bordered">
            <thead><tr><th>ID</th><th>Nombre</th><th>Correo</th><th>Telefono</th><th>Estado</th><th>Acción</th></tr></thead>
            <tbody id="usersTable"></tbody>
        </table>
    </div>

    <!--AUTHORS -->
    <div id="authorsTab" style="display:none;">
        <h4>Autores</h4>
        <table class="table table-bordered">
            <thead><tr><th>ID</th><th>Nombre</th><th>Nacionalidad</th><th>Estado</th><th>Acción</th></tr></thead>
            <tbody id="authorsTable"></tbody>
        </table>
    </div>

    <!-- LOANS -->
    <div id="loansTab" style="display:none;">
        <h4>Préstamos</h4>
        <table class="table table-bordered">
            <thead><tr><th>ID</th><th>Libro</th><th>Usuario</th><th>Estado</th><th>Acción</th></tr></thead>
            <tbody id="loansTable"></tbody>
        </table>
    </div>
    
    <a href="/Library/ExportExcelServlet"
        class="btn btn-success mb-3">
        📥 Exportar Excel
    </a>

    <h5>Agregar Autor</h5>
    <input id="authorName" placeholder="Nombre" class="form-control mb-2">
    <input id="authorLastname" placeholder="Apellido" class="form-control mb-2">
    <input id="authorNationality" placeholder="Nacionalidad" class="form-control mb-2">
    <button class="btn btn-primary" onclick="addAuthor()">Agregar Autor</button>
    
    <h5 class="mt-4">Agregar Libro</h5>
    <input id="bookTitle" placeholder="Título" class="form-control mb-2">
    <input id="bookIsbn" placeholder="ISBN" class="form-control mb-2">
    <input id="bookYear" placeholder="Año" class="form-control mb-2">
    <input id="bookAuthorId" placeholder="ID Autor" class="form-control mb-2">
    <div id="dropZone" class="border border-2 rounded p-4 text-center mb-2 bg-light">

        <p class="mb-2">Arrastra una imagen aquí</p>
        <p class="text-muted">o haz clic para seleccionar</p>

        <input type="file"
               id="bookImage"
               accept=".jpg,.jpeg,.png,.webp"
               hidden>

        <img id="previewImage"
             style="max-width:200px; display:none;"
             class="mt-3 rounded shadow">

    </div>
    
<button class="btn btn-success" onclick="addBook()">Agregar Libro</button>
    
</div>

<script src="admin.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>