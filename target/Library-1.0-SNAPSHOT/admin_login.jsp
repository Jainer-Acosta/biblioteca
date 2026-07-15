<%-- 
    Document   : admin_login
    Created on : 22/04/2026, 11:02:41 p. m.
    Author     : Jainer Acosta
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login Admin</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light d-flex align-items-center justify-content-center" style="height:100vh;">

<div class="card p-4 shadow" style="width: 350px;">
    <h3 class="text-center mb-3">🔐 Admin</h3>

    <input id="user" class="form-control mb-2" placeholder="Usuario">
    <input id="pass" type="password" class="form-control mb-3" placeholder="Contraseña">

    <button class="btn btn-primary w-100" onclick="login()">Ingresar</button>

    <div id="error" class="text-danger mt-2 text-center"></div>
</div>

<script>
async function login(){

    const user = document.getElementById("user").value;
    const pass = document.getElementById("pass").value;

    const res = await fetch("/Library/AdminLoginServlet", {
        method: "POST",
        body: new URLSearchParams({ user, pass })
    });

    if(res.ok){
        window.location.href = "admin.jsp";
    } else {
        document.getElementById("error").innerText = await res.text();
    }
}
</script>

</body>
</html>