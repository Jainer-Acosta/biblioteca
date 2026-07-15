<%-- 
    Document   : index
    Created on : 19/04/2026, 4:57:45 p. m.
    Author     : Jainer Acosta
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Biblioteca UPCA</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="estilos.css" rel="stylesheet">
</head>

<body class="bg-light">
<div id="alertContainer" class="position-fixed top-0 end-0 p-3" style="z-index: 9999;"></div>

<div class="d-flex justify-content-end p-3">
    <a href="admin_login.jsp" class="btn btn-dark">Admin</a>
</div>

<div class="container mt-4">

    <div class="d-flex justify-content-center mb-3">
    <img src="imagenes/logo.png"
     class="shadow-sm"
     style="width:250px; border-radius:20px; margin-right:20px;">
    </div>
    <h1 class="text-center mb-4">Biblioteca PCA</h1>
    <!-- 🔍 BUSCADOR -->
    <input type="text" id="search" class="form-control mb-4" placeholder="Buscar libro o autor...">

    <!-- 📚 LIBROS -->
    <div class="row" id="booksContainer"></div>

</div>

<!-- VENTANA EMERGENTE PARA REALIZAR EL PRESTAMO -->
<div class="modal fade" id="loanModal">
    <div class="modal-dialog">
        <div class="modal-content">

            <div class="modal-header">
                <h5 id="bookTitle"></h5>
            </div>

            <div class="modal-body">

                <form id="loanForm">

                    <input class="form-control mb-2" id="name" placeholder="Nombre" required>
                    <input class="form-control mb-2" id="lastname" placeholder="Apellido" required>
                    <input class="form-control mb-2" id="email" placeholder="Correo @pca.edu.co" required>
                    <input class="form-control mb-2" id="phone" placeholder="Teléfono" required>

                    <label>Fecha préstamo</label>
                    <input type="date" class="form-control mb-2" id="loanDate" required>

                    <label>Fecha devolución</label>
                    <input type="date" class="form-control mb-3" id="returnDate" readonly>

                    <button class="btn btn-primary w-100">Confirmar préstamo</button>

                </form>

            </div>
        </div>
    </div>
</div>

<!-- VENTANA EMERGENTE PARA EL RESUMEN DEL PRESTAMO -->
<div class="modal fade" id="summaryModal">
  <div class="modal-dialog">
    <div class="modal-content p-3">

      <h4>📚 Préstamo realizado</h4>

      <p><b>Libro:</b> <span id="sBook"></span></p>
      <p><b>Autor:</b> <span id="sAuthor"></span></p>
      <p><b>Usuario:</b> <span id="sUser"></span></p>
      <p><b>Fecha préstamo:</b> <span id="sLoan"></span></p>
      <p><b>Fecha devolución:</b> <span id="sReturn"></span></p>

      <button class="btn btn-success w-100" data-bs-dismiss="modal">
        Cerrar
      </button>

    </div>
  </div>
</div>

<!-- JS -->
<script src="app.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>