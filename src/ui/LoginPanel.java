package ui;

import service.RideService;
import utils.Validation;

import javax.swing.*;
import java.awt.*;

/** The first screen: log in with student ID and password, or go to the sign-up screen. */
public class LoginPanel extends JPanel {

    private final RideService service;
    private final Runnable onLoggedIn;
    private final JTextField idField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();

    public LoginPanel(RideService service, Runnable onLoggedIn, Runnable onCreateAccount) {
        this.service = service;
        this.onLoggedIn = onLoggedIn;

        UIHelper.styleField(idField);
        UIHelper.styleField(passwordField);
        idField.addActionListener(e -> passwordField.requestFocusInWindow());
        passwordField.addActionListener(e -> login());

        UIHelper.RoundedButton loginButton = UIHelper.primaryButton("Log In");
        loginButton.addActionListener(e -> login());
        UIHelper.RoundedButton createButton = UIHelper.secondaryButton("Create Account");
        createButton.addActionListener(e -> onCreateAccount.run());

        JPanel fields = new JPanel(new GridLayout(2, 1, 0, 14));
        fields.setOpaque(false);
        fields.add(UIHelper.fieldBlock("Student ID", idField));
        fields.add(UIHelper.fieldBlock("Password", passwordField));

        JPanel buttons = new JPanel(new GridLayout(1, 2, 12, 0));
        buttons.setOpaque(false);
        buttons.add(loginButton);
        buttons.add(createButton);
        JPanel buttonHolder = new JPanel(new BorderLayout(0, 8));
        buttonHolder.setOpaque(false);
        buttonHolder.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        buttonHolder.add(UIHelper.label("New to CampusLift? Create an account first.",
                UIHelper.SMALL_FONT, UIHelper.MUTED), BorderLayout.NORTH);
        buttonHolder.add(buttons, BorderLayout.CENTER);

        UIHelper.RoundedPanel card = UIHelper.card(new BorderLayout(0, 18));
        card.setBorder(BorderFactory.createEmptyBorder(26, 28, 26, 28));
        card.add(UIHelper.pageHeader("Welcome back", "Log in to find or offer a ride."), BorderLayout.NORTH);
        card.add(fields, BorderLayout.CENTER);
        card.add(buttonHolder, BorderLayout.SOUTH);

        UIHelper.buildAuthScreen(this, card, 420);
    }

    private void login() {
        if (Validation.isBlank(idField.getText()) || passwordField.getPassword().length == 0) {
            UIHelper.error(this, "Please enter your student ID and password.");
            return;
        }
        String error = service.login(idField.getText(), new String(passwordField.getPassword()));
        if (error != null) {
            UIHelper.error(this, error);
            passwordField.setText("");
            return;
        }
        clear();
        onLoggedIn.run();
    }

    /** Empties the form (after login or logout) so the next person starts clean. */
    public void clear() {
        idField.setText("");
        passwordField.setText("");
    }

    /** Pre-fills the student ID, used right after a new account is created. */
    public void setStudentId(String studentId) {
        idField.setText(studentId);
        passwordField.setText("");
        passwordField.requestFocusInWindow();
    }
}
