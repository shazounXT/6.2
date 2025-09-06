<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Survey Confirmation</title>
    <link rel="stylesheet" href="style/main.css">
</head>
<body>
    <div class="survey_frame">
        <h1>Thanks for filling out the survey</h1>

        <div class="confirmation-box">
            <p><b>First Name:</b> ${user.firstName}</p>
            <p><b>Last Name:</b> ${user.lastName}</p>
            <p><b>Email:</b> ${user.email}</p>
            <p><b>Date of Birth:</b> ${user.dateOfBirth}</p>
            <p><b>Heard From:</b> ${user.heardFrom}</p>
            <p><b>Wants Updates:</b> ${user.announcement}</p>
            <p><b>Email OK:</b> ${user.emailAnnouncement}</p>
            <p><b>Contact Via:</b> ${user.contact}</p>
        </div>

        <hr>

        <form action="emailList" method="post">
            <input type="hidden" name="action" value="join">
            <input type="submit" value="Return" class="submit-btn">
        </form>
    </div>
</body>
</html>
