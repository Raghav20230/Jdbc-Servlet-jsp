<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration Form</title>
</head>
<body>
<!-- Just repeat this pattern → input → type → name → break. -->
<form action="regForm" method="post">
    Name: <input type="text" name="username"/> <br/><br/>
    Email: <input type="text" name="email1"/> <br/><br/>
    Password: <input type="password" name="pass1"/> <br/><br/>
    
    Gender: 
    <input type="radio" name="gender" value="Male"/> Male
    <input type="radio" name="gender" value="Female"/> Female
    <input type="radio" name="gender" value="Other"/> Other
    <br/><br/>
    
    <select name="city1">
        <option>Select City</option>
        <option>Delhi</option>
        <option>Mumbai</option>
        <option>Pune</option>
        <option>Baber</option>
    </select> 
    <br/><br/>
    
    <input type="submit" value="Register"/>
</form>
</body>
</html>
