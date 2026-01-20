package testinginjakartaee.servlet;

import testinginjakartaee.common.VisitorDto;
import testinginjakartaee.ejb.VisitorsBean;
import testinginjakartaee.ejb.VisitorCountBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "Visitors", value = "/Visitors")
public class Visitors extends HttpServlet {
    @Inject
    private VisitorsBean visitorsBean;

    @Inject
    private VisitorCountBean visitorCountBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<VisitorDto> visitors = visitorsBean.getVisitors();
        request.setAttribute("visitors", visitors);
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        visitorsBean.addVisitor(name);
        response.sendRedirect(request.getContextPath() + "/Visitors");
    }
}