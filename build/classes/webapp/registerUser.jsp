<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Register User</title>
  <style>.err{color:#b00020;font-size:13px}</style>
  <script>
    const PASS_MIN=8, PASS_MAX=16;
    function validate(){
      const uid=document.forms[0].userId.value.trim();
      if(!/^\d{5,12}$/.test(uid)){ alert('User ID: 5-12 digits'); return false; }

      const full=document.forms[0].fullName.value.trim();
      if(!(full.length>0 && full.length<=20 && /^[A-Za-z ]{1,20}$/.test(full))){
        alert('Full Name: letters/spaces only, max 20'); return false;
      }

      const pwd=document.forms[0].pass.value;
      const re=new RegExp("^[A-Za-z0-9$%&*]{"+PASS_MIN+","+PASS_MAX+"}$");
      if(!re.test(pwd)){ alert('Password invalid: only letters, numbers, $ % & *; length 8-16'); return false; }

      const zip=document.forms[0].zip.value.trim();
      if(!/^\d{5}$/.test(zip)){ alert('Zip must be exactly 5 digits'); return false; }

      if(document.forms[0].country.value===""){ alert('Select country'); return false; }
      if(document.forms[0].username.value.trim()===""){ alert('Username required'); return false; }
      if(document.forms[0].userEmail.value.trim()===""){ alert('Email required'); return false; }

      return true;
    }
  </script>
</head>
<body>
  <div style="max-width:700px;margin:20px auto;font-family:Arial, sans-serif;">
    <h2>Register User</h2>

    <c:if test="${not empty error}">
      <div class="err">${error}</div>
    </c:if>

    <form action="<%=request.getContextPath()%>/RegisterServlet" method="post" onsubmit="return validate()">
      <table>
        <!-- Assignment 1 -->
        <tr><td>User ID:</td>
            <td><input name="userId" type="text" pattern="^\d{5,12}$" title="5-12 digits" required value="${userId != null ? userId : ''}"/></td></tr>

        <tr><td>Full Name:</td>
            <td><input name="fullName" type="text" maxlength="20" pattern="^[A-Za-z ]{1,20}$" title="Letters/spaces only" required value="${fullName != null ? fullName : ''}"/></td></tr>

        <tr><td>Password:</td>
            <td><input name="pass" type="password" pattern="^[A-Za-z0-9$%&*]{8,16}$" title="8-16; letters/numbers/$%&*" required/></td></tr>

        <tr><td>Country:</td>
            <td>
              <select name="country" required>
                <option value="">-- Select --</option>
                <option value="US">US</option>
                <option value="Canada">Canada</option>
                <option value="England">England</option>
              </select>
            </td></tr>

        <tr><td>Zip:</td>
            <td><input name="zip" type="text" pattern="^\d{5}$" title="Exactly 5 digits" required/></td></tr>

        <!-- Assignment 2 -->
        <tr><td>Username:</td>        <td><input name="username" type="text" required/></td></tr>
        <tr><td>User Email:</td>      <td><input name="userEmail" type="email" required/></td></tr>
        <tr><td>Preferred Name:</td>  <td><input name="preferredName" type="text"/></td></tr>
        <tr><td>Address:</td>         <td><input name="address" type="text"/></td></tr>

        <tr><td colspan="2" style="text-align:center;padding-top:10px;"><input type="submit" value="Register"/></td></tr>
      </table>
    </form>
  </div>
</body>
</html>
