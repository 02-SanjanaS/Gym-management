<form action="<%=request.getContextPath()%>/MainServlet" method="post">

<input type="hidden" name="operation" value="newRecord">

Member Name:
<input type="text" name="memberName" required><br><br>

Membership Type:
<input type="text" name="membershipType" required><br><br>

Joining Date:
<input type="date" name="joiningDate" required><br><br>

Duration (Months):
<input type="number" name="durationMonths" required><br><br>

Fees:
<input type="number" name="fees" required><br><br>

Remarks:
<input type="text" name="remarks"><br><br>

<input type="submit" value="Add Member">

</form>
