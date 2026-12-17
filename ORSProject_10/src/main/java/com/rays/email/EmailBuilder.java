
package com.rays.email;

public class EmailBuilder {

    // Forgot Password Email
    public static String getForgotPasswordMessage(
            String name, String resetLink) {

        StringBuilder msg = new StringBuilder();

        msg.append("<html><body>");
        msg.append("<h2>Hello " + name + "</h2>");
        msg.append("<p>You requested to reset your password.</p>");
        msg.append("<p>Click below to reset your password:</p>");
        msg.append("<a href='" + resetLink + "'>Reset Password</a>");
        msg.append("<p>If you did not request this, ignore this email.</p>");
        msg.append("</body></html>");

        return msg.toString();
    }

    // Change Password Email
    public static String getChangePasswordMessage(String name) {

        StringBuilder msg = new StringBuilder();

        msg.append("<html><body>");
        msg.append("<h2>Hello " + name + "</h2>");
        msg.append("<p>Your password has been changed successfully.</p>");
        msg.append("<p>If you did not make this change, please contact support.</p>");
        msg.append("</body></html>");

        return msg.toString();
    }

    // Registration Email
    public static String getRegistrationMessage(String name) {

        StringBuilder msg = new StringBuilder();

        msg.append("<html><body>");
        msg.append("<h2>Welcome " + name + "!</h2>");
        msg.append("<p>Your registration has been completed successfully.</p>");
        msg.append("<p>Thank you for joining us.</p>");
        msg.append("</body></html>");

        return msg.toString();
    }
}
