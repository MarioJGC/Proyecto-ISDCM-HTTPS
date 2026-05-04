<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Registro exitoso — ISDCM</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet"/>
</head>
<body class="bg-light min-vh-100 d-flex align-items-center justify-content-center">

<div class="container text-center" style="max-width:480px;">
    <div class="card border-0 shadow-sm rounded-3 p-5">
        <i class="bi bi-check-circle-fill text-success" style="font-size:4rem;"></i>
        <h3 class="fw-bold mt-3">¡Registro completado!</h3>
        <p class="text-muted">Tu cuenta ha sido creada correctamente a través de una conexión segura HTTPS.</p>
        <a href="registro.jsp" class="btn btn-outline-primary mt-2">
            <i class="bi bi-person-plus me-1"></i>Registrar otro usuario
        </a>
    </div>
    <p class="text-muted small mt-3">
        <i class="bi bi-shield-lock-fill me-1 text-success"></i>Conexión cifrada con TLS
    </p>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
