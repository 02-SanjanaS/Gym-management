<%@ page import="java.util.*,com.wipro.gym.bean.GymBean" %>
<html>
<head>
<title>All Members</title>
</head>
<body>

<h2>All Member Records</h2>

<%
List<GymBean> list = (List<GymBean>) request.getAttribute("memberList");

if(list == null || list.size() == 0){
%>
    <h3>No records available!</h3>
<%
} else {
%>

<table border="1">
<tr>
<th>Record ID</th>
<th>Name</th>
<th>Type</th>
<th>Joining Date</th>
<th>Duration</th>
<th>Fees</th>
<th>Remarks</th>
</tr>

<%
for(GymBean bean : list){
%>
<tr>
<td><%= bean.getRecordId() %></td>
<td><%= bean.getMemberName() %></td>
<td><%= bean.getMembershipType() %></td>
<td><%= bean.getJoiningDate() %></td>
<td><%= bean.getDurationMonths() %></td>
<td><%= bean.getFees() %></td>
<td><%= bean.getRemarks() %></td>
</tr>
<%
}
%>

</table>

<%
}
%>

</body>
</html>
