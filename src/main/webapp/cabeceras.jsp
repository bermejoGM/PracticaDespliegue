<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Información de Cabeceras</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(135deg, #f0f4f8, #e6ebef);
            font-family: 'Segoe UI', sans-serif;
        }

        .info-container {
            max-width: 700px;
            margin: 5rem auto;
            background: #fff;
            border-radius: 1rem;
            padding: 2rem;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
        }

        .info-container p {
            padding: 0.75rem;
            margin: 0.5rem 0;
            background: #f8f9fa;
            border-left: 4px solid #0d6efd;
            border-radius: 0.5rem;
            font-size: 0.95rem;
        }

        .info-container p strong {
            color: #0d6efd;
            font-weight: 600;
        }

        .btn-custom {
            border-radius: 20px;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="info-container">
        <h2 class="text-center text-primary mb-4">📋 Información de la Solicitud</h2>

        <%
            String metodoHttp = request.getMethod();
            String requestUri = request.getRequestURI();
            String requestUrl = request.getRequestURL().toString();
            String contextPath = request.getContextPath();
            String servletPath = request.getServletPath();
            String ipCliente = request.getRemoteAddr();
            String ipLocal = request.getLocalAddr();
            int port = request.getLocalPort();
            String scheme = request.getScheme();
            String host = request.getHeader("host");
            String url = scheme + "://" + host + contextPath + servletPath;
            String url2 = scheme + "://" + ipLocal + ":" + port + contextPath + servletPath;
        %>

        <p><strong>Método HTTP:</strong> <%= metodoHttp %>
        </p>
        <p><strong>Request URI:</strong> <%= requestUri %>
        </p>
        <p><strong>Request URL:</strong> <%= requestUrl %>
        </p>
        <p><strong>Context Path:</strong> <%= contextPath %>
        </p>
        <p><strong>Servlet Path:</strong> <%= servletPath %>
        </p>
        <p><strong>IP Cliente:</strong> <%= ipCliente %>
        </p>
        <p><strong>IP Local:</strong> <%= ipLocal %>
        </p>
        <p><strong>Puerto:</strong> <%= port %>
        </p>
        <p><strong>Scheme:</strong> <%= scheme %>
        </p>
        <p><strong>Host:</strong> <%= host %>
        </p>
        <p><strong>URL completa:</strong> <%= url %>
        </p>
        <p><strong>URL alternativa:</strong> <%= url2 %>
        </p>

        <div class="mt-4">
            <a href="<%= request.getContextPath() %>/" class="btn btn-secondary btn-custom">⬅️ Volver al inicio</a>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
