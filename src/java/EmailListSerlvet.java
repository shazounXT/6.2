import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;


@WebServlet("/emailList")
public class EmailListSerlvet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {
        String url = "/index.html";
        
        String action = request.getParameter("action");
        if (action == null) {
            action = "join";
        }

        String firstName = null;
        String lastName = null;
        String email = null;
        String dateOfBirth = null;
        String heardFrom = null;
        String announcement = null;
        String emailAnnouncement = null;
        String contact = null;

        if (action.equals("join")) {
            url = "/index.html";
        } 
        else if (action.equals("add")) {
            firstName = request.getParameter("firstName");
            lastName  = request.getParameter("lastName");
            email     = request.getParameter("email");
            dateOfBirth =request.getParameter("dateOfBirth");
            heardFrom = request.getParameter("heard");
            announcement = request.getParameter("announcement");
            emailAnnouncement = request.getParameter("emailAnnouncement");
            if(announcement == null){
                announcement = "No";
            }
            if(emailAnnouncement == null){
                emailAnnouncement = "No";
            }
            contact = request.getParameter("contact");
            
        }

        // tạo User object
        User user = new User(firstName, lastName, email, dateOfBirth,heardFrom,announcement,emailAnnouncement,contact);

        // validate dữ liệu
        if (firstName == null || lastName == null || email == null ||
            firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()) {
            url = "/index.html";
        } else {
            url = "/confirmation.jsp";
        }

        // set attribute để JSP sử dụng
        request.setAttribute("user", user);

        // forward đến view-;
        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }
    
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {
        doPost(request, response);
    }    
}
