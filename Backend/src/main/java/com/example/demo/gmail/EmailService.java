package com.example.demo.gmail;

import java.util.Base64;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.Response;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Attachments;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;

@Component
public class EmailService {

	@Value("${sendgrid.api.key}")
	private String apiKey;

	@Value("${sendgrid.from.email}")
	private String fromEmail;

	public void sendMail(String to, String subject, String draft) {

		try {
			Email from = new Email(fromEmail);
			Email toEmail = new Email(to);
			Content content = new Content("text/html", draft);

			Mail mail = new Mail(from, subject, toEmail, content);

			SendGrid sg = new SendGrid(apiKey);
			Request rq = new Request();

			rq.setMethod(Method.POST);
			rq.setEndpoint("mail/send");
			rq.setBody(mail.build());

			Response rs = sg.api(rq);

			System.out.println("Email Status: " + rs.getStatusCode());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void sendOtpMail(String to, String otp) {

		String subject = "TechRel Hostel - OTP Verification";

		String htmlTemplate = "<!DOCTYPE html>" + "<html>" + "<head>" + "<meta charset='UTF-8'>" + "</head>"
				+ "<body style='margin:0;padding:0;background:linear-gradient(135deg,#1e3c72,#2a5298);font-family:Arial,sans-serif;'>"
				+

				"<table width='100%' cellpadding='0' cellspacing='0'>" + "<tr><td align='center'>" +

				"<table width='500' cellpadding='0' cellspacing='0' style='margin:40px auto;background:#ffffff;border-radius:15px;padding:30px;text-align:center;box-shadow:0 10px 25px rgba(0,0,0,0.2);'>"
				+

				// LOGO
				"<tr><td>"
				+ "<img src='https://yourdomain.com/images/techrel-logo.png' width='120' style='margin-bottom:20px;' />"
				+ "</td></tr>" +

				// TITLE
				"<tr><td>" + "<h2 style='margin:0;color:#1e3c72;'>TechRel Hostel</h2>"
				+ "<p style='color:#555;margin-top:5px;'>Email Verification</p>" + "</td></tr>" +

				// OTP BOX
				"<tr><td style='padding:25px 0;'>" + "<div style='font-size:36px;font-weight:bold;letter-spacing:8px;"
				+ "background:linear-gradient(90deg,#ff512f,#dd2476);"
				+ "color:#ffffff;padding:18px 30px;border-radius:10px;display:inline-block;'>" + otp + "</div>"
				+ "</td></tr>" +

				// MESSAGE
				"<tr><td>" + "<p style='color:#666;font-size:14px;'>This OTP is valid for <b>5 minutes</b>.</p>"
				+ "<p style='color:#aaa;font-size:12px;'>If you did not request this, please ignore this email.</p>"
				+ "</td></tr>" +

				"</table>" +

				"</td></tr>" + "</table>" +

				"</body>" + "</html>";

		sendMail(to, subject, htmlTemplate);
	}

	public void sendStudentLoginDetails(String to, String email, String mobile) {

		String subject = "TechRel Hostel - Student Login Details";

		String htmlTemplate = "<html>" + "<body style='font-family:Arial;background:#f4f6f8;padding:30px'>"
				+ "<div style='max-width:500px;margin:auto;background:white;padding:30px;border-radius:10px;text-align:center'>"
				+

				"<h2 style='color:#1e3c72'>Welcome to TechRel Hostel 🎓</h2>"
				+ "<p>Your account has been created successfully.</p>" +

				"<div style='background:#f2f2f2;padding:15px;border-radius:8px;margin:20px 0;text-align:left'>"
				+ "<p><b>Username:</b> " + email + "</p>" + "<p><b>Password:</b> " + mobile + "</p>" + "</div>" +

				"<p style='color:#777'>Please login and change your password after first login.</p>" +

				"</div>" + "</body>" + "</html>";

		sendMail(to, subject, htmlTemplate);
	}
// for Recept Send to Email
	public void sendReceiptEmail(String to, byte[] pdfBytes, String receiptNumber) {

	    try {
	        Email from = new Email(fromEmail);
	        Email toEmail = new Email(to);
	        String subject = "TechRel Hostel - Fee Receipt #" + receiptNumber;

	        String htmlTemplate = "<!DOCTYPE html>" +
	                "<html>" +
	                "<head>" +
	                "<meta charset='UTF-8'>" +
	                "</head>" +
	                "<body style='margin:0;padding:0;background:#f4f6f9;font-family:Arial,sans-serif;'>" +

	                "<table width='100%' cellpadding='0' cellspacing='0'>" +
	                "<tr><td align='center'>" +

	                "<table width='500' cellpadding='0' cellspacing='0' style='margin:40px auto;background:#ffffff;border-radius:15px;padding:30px;text-align:center;box-shadow:0 8px 20px rgba(0,0,0,0.1);'>" +

	                // LOGO
	                "<tr><td>" +
	                "<img src='https://yourdomain.com/images/techrel-logo.png' width='120' style='margin-bottom:20px;' />" +
	                "</td></tr>" +

	                // TITLE
	                "<tr><td>" +
	                "<h2 style='margin:0;color:#1e3c72;'>TechRel Hostel</h2>" +
	                "<p style='color:#666;margin-top:5px;'>Fee Payment Confirmation</p>" +
	                "</td></tr>" +

	                // SUCCESS BOX
	                "<tr><td style='padding:25px 0;'>" +
	                "<div style='background:linear-gradient(90deg,#00c853,#64dd17);color:white;padding:15px 25px;border-radius:10px;font-size:18px;font-weight:bold;'>" +
	                "Payment Successful ✅" +
	                "</div>" +
	                "</td></tr>" +

	                // RECEIPT INFO
	                "<tr><td>" +
	                "<p style='font-size:15px;color:#444;'>Your payment has been successfully processed.</p>" +
	                "<p style='font-size:14px;color:#555;'>Receipt Number: <b>" + receiptNumber + "</b></p>" +
	                "<p style='font-size:14px;color:#777;'>The official receipt is attached as a PDF file.</p>" +
	                "</td></tr>" +

	                // FOOTER
	                "<tr><td style='padding-top:20px;border-top:1px solid #eee;margin-top:20px;'>" +
	                "<p style='font-size:12px;color:#aaa;'>If you have any questions, please contact hostel administration.</p>" +
	                "<p style='font-size:12px;color:#aaa;'>© 2026 TechRel Hostel. All rights reserved.</p>" +
	                "</td></tr>" +

	                "</table>" +
	                "</td></tr>" +
	                "</table>" +

	                "</body></html>";

	        Content content = new Content("text/html", htmlTemplate);

	        Mail mail = new Mail(from, subject, toEmail, content);

	        Attachments attachments = new Attachments();
	        attachments.setContent(Base64.getEncoder().encodeToString(pdfBytes));
	        attachments.setType("application/pdf");
	        attachments.setFilename("Receipt_" + receiptNumber + ".pdf");
	        attachments.setDisposition("attachment");

	        mail.addAttachments(attachments);

	        SendGrid sg = new SendGrid(apiKey);
	        Request request = new Request();

	        request.setMethod(Method.POST);
	        request.setEndpoint("mail/send");
	        request.setBody(mail.build());

	        sg.api(request);

	        System.out.println("Receipt email sent successfully.");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}
