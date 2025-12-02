<%@page import="Bean.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background: #gray;
        text-align: center;
        padding-top: 120px;
    }

    .welcome-box {
        background: white;
        padding: 40px;
        width: 600px;
        margin: auto;
        border-radius: 20px;
      
        box-shadow: 0px 0px 10px 10px;
    }

    h1 {
        color: purple;
        margin-bottom: 10px;
        font-size: 32px;
    }

    h2 {
        color: blue;
        margin-top: 0;
        font-size: 24px;
    }
</style>

</head>
<body>


  <div class="welcome-box">
        <h1>Welcome To Ziegler Aerospace</h1>

        <h2>
        <%
            UserBean ub = (UserBean)application.getAttribute("UserBean");
            out.println(ub.getUser_name() + ", Happy to see you !!!");
        %>
        </h2>
    </div>
</body>
</html>
