package ui;

import model.Ride;
import model.User;
import service.RideService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The main window. An outer CardLayout switches between the login screen, the sign-up screen
 * and the app itself (sidebar + pages). The app opens on the login screen.
 */
public class MainFrame extends JFrame {

    public static final String DASHBOARD = "Dashboard";
    public static final String FIND_RIDES = "Find Rides";
    public static final String OFFER_RIDE = "Offer a Ride";
    public static final String MY_RIDES = "My Rides";
    public static final String PROFILE = "Profile";
    public static final String HISTORY = "History";

    private static final String[] PAGES = {DASHBOARD, FIND_RIDES, OFFER_RIDE, MY_RIDES, PROFILE, HISTORY};

    // names of the three top-level screens
    private static final String LOGIN_SCREEN = "login";
    private static final String REGISTER_SCREEN = "register";
    private static final String APP_SCREEN = "app";

    private final RideService service;
    private final CardLayout screenCards = new CardLayout();
    private final JPanel screens = new JPanel(screenCards);
    private final CardLayout pageCards = new CardLayout();
    private final JPanel content = new JPanel(pageCards);
    private final Map<String, NavButton> navButtons = new LinkedHashMap<>();

    private final LoginPanel loginPanel;
    private final RegisterPanel registerPanel;
    private final DashboardPanel dashboardPanel;
    private final FindRidesPanel findRidesPanel;
    private final OfferRidePanel offerRidePanel;
    private final MyRidesPanel myRidesPanel;
    private final ProfilePanel profilePanel;
    private final HistoryPanel historyPanel;

    private final JLabel userNameLabel = UIHelper.label(" ", UIHelper.BOLD_FONT, Color.WHITE);
    private final JLabel userIdLabel = UIHelper.label(" ", UIHelper.SMALL_FONT, UIHelper.SIDEBAR_TEXT_MUTED);

    public MainFrame(RideService service) {
        super("CampusLift");
        this.service = service;

        loginPanel = new LoginPanel(service, this::openApp, () -> screenCards.show(screens, REGISTER_SCREEN));
        registerPanel = new RegisterPanel(service, this::afterRegistration,
                () -> screenCards.show(screens, LOGIN_SCREEN));
        dashboardPanel = new DashboardPanel(service, this::showPage);
        findRidesPanel = new FindRidesPanel(service);
        offerRidePanel = new OfferRidePanel(service, this::showPage);
        myRidesPanel = new MyRidesPanel(service, this::editRide);
        profilePanel = new ProfilePanel(service, this::updateUserInfo);
        historyPanel = new HistoryPanel(service);

        content.setBackground(UIHelper.BG);
        content.add(dashboardPanel, DASHBOARD);
        content.add(findRidesPanel, FIND_RIDES);
        content.add(offerRidePanel, OFFER_RIDE);
        content.add(myRidesPanel, MY_RIDES);
        content.add(profilePanel, PROFILE);
        content.add(historyPanel, HISTORY);

        JPanel app = new JPanel(new BorderLayout());
        app.add(buildSidebar(), BorderLayout.WEST);
        app.add(content, BorderLayout.CENTER);

        screens.add(loginPanel, LOGIN_SCREEN);
        screens.add(registerPanel, REGISTER_SCREEN);
        screens.add(app, APP_SCREEN);
        add(screens);
        screenCards.show(screens, LOGIN_SCREEN);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(960, 680));
        setSize(1180, 740);
        setLocationRelativeTo(null);
    }

    // ------------------------------------------------------------- navigation

    /** Called after a successful login. */
    private void openApp() {
        updateUserInfo();
        screenCards.show(screens, APP_SCREEN);
        showPage(DASHBOARD);
    }

    /** After creating an account the student is sent to the login screen with the ID filled in. */
    private void afterRegistration(String studentId) {
        loginPanel.setStudentId(studentId);
        screenCards.show(screens, LOGIN_SCREEN);
    }

    private void logout() {
        if (!UIHelper.confirm(this, "Do you want to log out?")) return;
        service.logout();
        loginPanel.clear();
        screenCards.show(screens, LOGIN_SCREEN);
    }

    /** Shows one page and reloads its data so it is never out of date. */
    public void showPage(String page) {
        switch (page) {
            case DASHBOARD: dashboardPanel.refresh(); break;
            case FIND_RIDES: findRidesPanel.refresh(); break;
            case OFFER_RIDE: offerRidePanel.refresh(); break;
            case MY_RIDES: myRidesPanel.refresh(); break;
            case PROFILE: profilePanel.refresh(); break;
            case HISTORY: historyPanel.refresh(); break;
            default: return;
        }
        pageCards.show(content, page);
        for (Map.Entry<String, NavButton> entry : navButtons.entrySet()) {
            entry.getValue().setActive(entry.getKey().equals(page));
        }
    }

    /** Called from My Rides when the driver presses "Edit Ride". */
    private void editRide(Ride ride) {
        offerRidePanel.startEdit(ride);
        showPage(OFFER_RIDE);
    }

    private void updateUserInfo() {
        User user = service.getCurrentUser();
        if (user == null) return;
        userNameLabel.setText(user.getName().isBlank() ? "Unnamed student" : user.getName());
        userIdLabel.setText("ID: " + user.getStudentId());
    }

    // ----------------------------------------------------------------- sidebar

    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(UIHelper.SIDEBAR);
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.add(new UIHelper.LogoPanel(), BorderLayout.NORTH);

        JPanel nav = new JPanel();
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
        nav.setOpaque(false);
        nav.setBorder(new EmptyBorder(8, 12, 8, 12));
        for (String page : PAGES) {
            NavButton button = new NavButton(page);
            button.addActionListener(e -> showPage(page));
            navButtons.put(page, button);
            nav.add(button);
            nav.add(Box.createVerticalStrut(6));
        }
        sidebar.add(nav, BorderLayout.CENTER);
        sidebar.add(buildUserBox(), BorderLayout.SOUTH);
        return sidebar;
    }

    private JPanel buildUserBox() {
        UIHelper.RoundedButton logoutButton = new UIHelper.RoundedButton(
                "Log Out", UIHelper.SIDEBAR_HOVER, Color.WHITE);
        logoutButton.addActionListener(e -> logout());

        JPanel box = new JPanel(new BorderLayout(0, 12));
        box.setOpaque(false);
        box.setBorder(new EmptyBorder(14, 20, 20, 20));
        JPanel text = new JPanel(new GridLayout(2, 1, 0, 2));
        text.setOpaque(false);
        text.add(userNameLabel);
        text.add(userIdLabel);
        box.add(text, BorderLayout.NORTH);
        box.add(logoutButton, BorderLayout.SOUTH);
        return box;
    }

    // ------------------------------------------------------ custom components

    /** Sidebar button that highlights when it is the open page or when the mouse is over it. */
    private static class NavButton extends JButton {
        private boolean active;
        private boolean hover;

        NavButton(String text) {
            super(text);
            setFont(new Font("SansSerif", Font.BOLD, 14));
            setForeground(Color.WHITE);
            setHorizontalAlignment(SwingConstants.LEFT);
            setBorder(new EmptyBorder(0, 20, 0, 10));
            setContentAreaFilled(false);
            setFocusPainted(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setAlignmentX(Component.LEFT_ALIGNMENT);
            setPreferredSize(new Dimension(190, 44));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hover = false;
                    repaint();
                }
            });
        }

        void setActive(boolean active) {
            this.active = active;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (active) {
                g2.setColor(UIHelper.SIDEBAR_ACTIVE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(UIHelper.ACCENT);
                g2.fillRoundRect(0, 10, 4, getHeight() - 20, 4, 4);
            } else if (hover) {
                g2.setColor(UIHelper.SIDEBAR_HOVER);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
