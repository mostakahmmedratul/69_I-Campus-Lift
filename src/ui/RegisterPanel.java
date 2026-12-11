package ui;

import model.User;
import service.RideService;
import utils.PasswordUtil;
import utils.Validation;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

/** Create-account screen. A new account needs a unique student ID and a password. */
public class RegisterPanel extends JPanel {

    private final RideService service;
    private final Consumer<String> onRegistered;

    private final JTextField idField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextField departmentField = new JTextField();
    private final JTextField phoneField = new JTextField();
    private final JTextField emailField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JPasswordField confirmField = new JPasswordField();

    /** onRegistered receives the new student ID; onBack returns to the login screen. */
    public RegisterPanel(RideService service, Consumer<String> onRegistered, Runnable onBack) {
        this.service = service;
        this.onRegistered = onRegistered;

        for (JTextField f : new JTextField[]{idField, nameField, departmentField, phoneField,
                emailField, passwordField, confirmField}) {
            UIHelper.styleField(f);
        }
        confirmField.addActionListener(e -> register());

        JPanel fields = new JPanel(new GridLayout(4, 2, 16, 14));
        fields.setOpaque(false);
        fields.add(UIHelper.fieldBlock("Student ID", idField));
        fields.add(UIHelper.fieldBlock("Full name", nameField));
        fields.add(UIHelper.fieldBlock("Department", departmentField));
        fields.add(UIHelper.fieldBlock("Phone number", phoneField));
        fields.add(UIHelper.fieldBlock("Email address", emailField));
        fields.add(UIHelper.fieldBlock("Password", passwordField));
        fields.add(UIHelper.fieldBlock("Confirm password", confirmField));
        fields.add(UIHelper.label("<html>Use at least " + Validation.MIN_PASSWORD_LENGTH
                + " characters for your password.</html>", UIHelper.SMALL_FONT, UIHelper.MUTED));

        UIHelper.RoundedButton createButton = UIHelper.primaryButton("Create Account");
        UIHelper.RoundedButton backButton = UIHelper.secondaryButton("Back to Login");
        createButton.addActionListener(e -> register());
        backButton.addActionListener(e -> {
            clear();
            onBack.run();
        });
        JPanel buttons = UIHelper.buttonRow(createButton, backButton);
        buttons.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        UIHelper.RoundedPanel card = UIHelper.card(new BorderLayout(0, 18));
        card.setBorder(BorderFactory.createEmptyBorder(26, 28, 26, 28));
        card.add(UIHelper.pageHeader("Create your account", "It takes less than a minute."), BorderLayout.NORTH);
        card.add(fields, BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);

        UIHelper.buildAuthScreen(this, card, 620);
    }

    private void register() {
        String id = idField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirm = new String(confirmField.getPassword());

        String error = Validation.validateProfile(id, nameField.getText(), departmentField.getText(),
                phoneField.getText(), emailField.getText());
        if (error == null && !Validation.isValidPassword(password)) {
            error = "The password must be at least " + Validation.MIN_PASSWORD_LENGTH + " characters long.";
        }
        if (error == null && !password.equals(confirm)) {
            error = "The two passwords do not match.";
        }
        if (error == null) {
            error = service.addUser(new User(id, nameField.getText().trim(), departmentField.getText().trim(),
                    phoneField.getText().trim(), emailField.getText().trim(), PasswordUtil.hash(id, password)));
        }
        if (error != null) {
            UIHelper.error(this, error);
            return;
        }
        UIHelper.info(this, "Your account was created. Please log in.");
        clear();
        onRegistered.accept(id);
    }

    public void clear() {
        for (JTextField f : new JTextField[]{idField, nameField, departmentField, phoneField,
                emailField, passwordField, confirmField}) {
            f.setText("");
        }
    }
}
