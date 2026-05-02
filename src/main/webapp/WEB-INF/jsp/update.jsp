<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Update Employee</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>Update Employee</h1>
        <hr>
        
        <form:form action="${pageContext.request.contextPath}/updateEmployee" modelAttribute="employee" method="POST">
            <!-- Hidden field to map the ID so it updates rather than creates -->
            <form:hidden path="id" />
            
            <div class="form-group">
                <label>Name:</label>
                <form:input path="name" required="required" class="form-control" />
            </div>
            
            <div class="form-group">
                <label>Email:</label>
                <form:input path="email" required="required" type="email" class="form-control" />
            </div>

            <div class="form-group">
                <label>Department:</label>
                <form:select path="department.id" class="form-control">
                    <c:forEach var="dept" items="${departments}">
                        <form:option value="${dept.id}">${dept.name}</form:option>
                    </c:forEach>
                </form:select>
            </div>

            <button type="submit" class="btn btn-primary">Update Employee</button>
            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">Back to List</a>
        </form:form>
    </div>
</body>
</html>
