package product__management;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.eclipse.jdt.internal.compiler.ast.ArrayAllocationExpression;

@WebServlet(name="productServlte", urlPatterns = {"/product"})
public class ProductServlet extends HttpServlet{

	List<Product> listProduct=new ArrayList<Product>();
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		 String tenSanPham = req.getParameter("tenSanPham");
	     String soLuongStr = req.getParameter("soLuong");
	     String giaBanStr = req.getParameter("giaBan");

	     if (tenSanPham != null && soLuongStr != null && giaBanStr != null){
	            int soLuong = Integer.parseInt(soLuongStr);
	            int giaBan = Integer.parseInt(giaBanStr);
	            Product product = new Product(tenSanPham, soLuong, giaBan);
	            listProduct.add(product);
	     }
			
		req.setAttribute("listProduct", listProduct);
		req.getRequestDispatcher("product.jsp").forward(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		 String tenSanPham = req.getParameter("tenSanPham");
	     String soLuongStr = req.getParameter("soLuong");
	     String giaBanStr = req.getParameter("giaBan");

	     if (tenSanPham != null && soLuongStr != null && giaBanStr != null){
	            int soLuong = Integer.parseInt(soLuongStr);
	            int giaBan = Integer.parseInt(giaBanStr);
	            Product product = new Product(tenSanPham, soLuong, giaBan);
	            listProduct.add(product);
	     }
			
		req.setAttribute("listProduct", listProduct);
		req.getRequestDispatcher("product.jsp").forward(req, resp);
	}

}
