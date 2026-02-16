<%@ page import="com.wipro.gym.bean.GymBean" %>
<html>
<head>
<title>Display Member</title>
</head>
<body>

<h2>Member Details</h2>

<%
GymBean bean = (GymBean) request.getAttribute("gymBean");

if(bean == null){
%>
    <h3>No matching records exists! Please try again!</h3>
<%
} else {
%>

Record ID: <%= bean.getRecordId() %> <br><br>
Member Name: <%= bean.getMemberName() %> <br><br>
Membership Type: <%= bean.getMembershipType() %> <br><br>
Joining Date: <%= bean.getJoiningDate() %> <br><br>
Duration: <%= bean.getDurationMonths() %> <br><br>
Fees: <%= bean.getFees() %> <br><br>
Remarks: <%= bean.getRemarks() %> <br><br>

<%
}
%>

</body>
</html>
