package thanhdo.edu;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/StudentsServlet")
public class StudentsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final StudentDao dao = new StudentDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // 1. Lay danh sach tu MySQL qua DAO
            List<Student> list = dao.findAll();
            // 2. Gan du lieu vao request
            request.setAttribute("students", list);

//            // 3. Neu co editId, lay sinh vien can sua
            String editId = request.getParameter("editId");
            if (editId != null && !editId.isBlank()) {
                Student editing = dao.findById(Integer.parseInt(editId));
                if (editing == null) {
                    response.sendError(404, "Khong tim thay sinh vien");
                    return;
                }
                request.setAttribute("editStudent", editing);
            }
            // 4. Forward den JSP. Servlet khong sinh HTML
            request.getRequestDispatcher("/WEB-INF/views/students.jsp")
                    .forward(request, response);
        } catch (NumberFormatException e) {
            response.sendError(400, "ID phai la so nguyen");
        } catch (SQLException e) {
            getServletContext().log("SQL error", e);
            throw new ServletException("Khong the lay du lieu MySQL", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        try {
            if ("add".equals(action) || "update".equals(action)) {
                String name = request.getParameter("fullName");
                String email = request.getParameter("email");
                if (name == null || name.isBlank() || name.length() > 100
                        || email == null || email.isBlank() || email.length() > 150) {
                    response.sendError(400, "Ho ten hoac email khong hop le");
                    return;
                }
                if ("add".equals(action)) {
                    dao.insert(name.trim(), email.trim());
                } else {
                    int id = Integer.parseInt(request.getParameter("id"));
                    dao.update(id, name.trim(), email.trim());
                }
            } else if ("delete".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                dao.delete(id);
            } else {
                response.sendError(400, "Action khong hop le");
                return;
            }
            // Post/Redirect/Get: tranh gui lai form khi refresh
            response.sendRedirect(request.getContextPath() + "/StudentsServlet");
        } catch (NumberFormatException e) {
            response.sendError(400, "ID phai la so nguyen");
        } catch (SQLException e) {
            getServletContext().log("SQL error", e);
            throw new ServletException("Loi truy van MySQL", e);
        }
    	request.setCharacterEncoding("UTF-8");
		// nhan hanh dong tu form
		String action1 = request.getParameter("action");
		try{
			if("delete".equals(action1)) {
		
			int id= Integer.parseInt(request.getParameter("id"));
			// goi dao xoa
			dao.delete(id);
			response.sendRedirect(
					request.getContextPath() + "/StudentsServlet");
		}}catch (Exception e) {
			 // Ghi lỗi SQL ra Console
            getServletContext().log("SQL error", e);

            response.sendError(
                    500, "Lỗi CSDL: xem log Tomcat");
		}
    }
}
