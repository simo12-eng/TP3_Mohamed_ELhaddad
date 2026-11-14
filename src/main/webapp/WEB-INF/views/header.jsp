<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Title</title>
  </head>
  <body>
  <style>
      body.dark {
          background-color: #222;
          color: white;
      }
  </style>

  <body class="${cookie.theme.value == 'dark' ? 'dark' : ''}">
  </body>
</html>
