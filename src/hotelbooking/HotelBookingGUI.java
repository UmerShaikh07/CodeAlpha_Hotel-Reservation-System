package hotelbooking;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class HotelBookingGUI extends JFrame {

    private JTextField nameField;
    private JTextField phoneField;
    private JTextField checkInField;
    private JTextField checkOutField;
    private JTextField bookingIdField;

    private JComboBox<String> roomTypeBox;
    private JComboBox<String> roomNumberBox;
    private JComboBox<String> paymentBox;

    private JTextArea outputArea;

    private JLabel availableLabel;
    private JLabel bookedLabel;
    private JLabel totalLabel;
    private JLabel amountLabel;

    private final HotelManager hotelManager;

    private final Color OLIVE = new Color(91, 102, 46);
    private final Color OLIVE_DARK = new Color(48, 56, 27);
    private final Color OLIVE_LIGHT = new Color(121, 132, 67);

    private final Color CREAM = new Color(247, 246, 238);
    private final Color WHITE = new Color(255, 255, 255);
    private final Color TEXT = new Color(42, 48, 31);
    private final Color MUTED = new Color(105, 111, 91);

    private final Color BORDER = new Color(218, 220, 204);

    private final Color GREEN = new Color(54, 122, 73);
    private final Color RED = new Color(177, 62, 62);

    public HotelBookingGUI() {

        hotelManager = new HotelManager();

        setTitle(
                "CodeAlpha Hotel - Reservation Management System"
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setMinimumSize(
                new Dimension(1100, 700)
        );

        setSize(
                1250,
                780
        );

        setLocationRelativeTo(null);

        createInterface();

        setExtendedState(
                JFrame.MAXIMIZED_BOTH
        );
    }

    private void createInterface() {

        JPanel root =
                new JPanel(new BorderLayout());

        root.setBackground(CREAM);

        root.add(
                createSidebar(),
                BorderLayout.WEST
        );

        JPanel content =
                new JPanel(
                        new BorderLayout()
                );

        content.setBackground(CREAM);

        content.add(
                createHeader(),
                BorderLayout.NORTH
        );

        content.add(
                createMainContent(),
                BorderLayout.CENTER
        );

        content.add(
                createFooter(),
                BorderLayout.SOUTH
        );

        root.add(
                content,
                BorderLayout.CENTER
        );

        add(root);

        updateStatistics();
    }

    private JPanel createSidebar() {

        JPanel sidebar =
                new JPanel(
                        new BorderLayout()
                );

        sidebar.setPreferredSize(
                new Dimension(235, 0)
        );

        sidebar.setBackground(
                OLIVE_DARK
        );

        sidebar.setBorder(
                new EmptyBorder(
                        25,
                        18,
                        20,
                        18
                )
        );

        JPanel brand =
                new JPanel(
                        new GridLayout(3, 1)
                );

        brand.setOpaque(false);

        JLabel symbol =
                new JLabel("◆");

        symbol.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        symbol.setForeground(
                new Color(211, 218, 157)
        );

        symbol.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        28
                )
        );

        JLabel code =
                new JLabel("CODE ALPHA");

        code.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        code.setForeground(
                WHITE
        );

        code.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        18
                )
        );

        JLabel hotel =
                new JLabel("HOTEL");

        hotel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        hotel.setForeground(
                new Color(211, 218, 157)
        );

        hotel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        13
                )
        );

        brand.add(symbol);
        brand.add(code);
        brand.add(hotel);

        sidebar.add(
                brand,
                BorderLayout.NORTH
        );

        JPanel menu =
                new JPanel(
                        new GridLayout(
                                6,
                                1,
                                0,
                                10
                        )
                );

        menu.setOpaque(false);

        JButton dashboard =
                sideButton("▣   DASHBOARD");

        JButton booking =
                sideButton("＋   NEW BOOKING");

        JButton view =
                sideButton("▤   VIEW BOOKING");

        JButton cancel =
                sideButton("×   CANCEL BOOKING");

        JButton refresh =
                sideButton("↻   REFRESH");

        JButton exit =
                sideButton("⇥   EXIT");

        menu.add(dashboard);
        menu.add(booking);
        menu.add(view);
        menu.add(cancel);
        menu.add(refresh);
        menu.add(exit);

        sidebar.add(
                menu,
                BorderLayout.CENTER
        );

        dashboard.addActionListener(
                e -> updateStatistics()
        );

        booking.addActionListener(
                e -> clearFields()
        );

        view.addActionListener(
                e -> viewBooking()
        );

        cancel.addActionListener(
                e -> cancelBooking()
        );

        refresh.addActionListener(
                e -> {
                    searchRooms();
                    updateStatistics();
                }
        );

        exit.addActionListener(
                e -> System.exit(0)
        );

        JPanel status =
                new JPanel(
                        new GridLayout(2, 1)
                );

        status.setOpaque(false);

        JLabel online =
                new JLabel("●  SYSTEM ONLINE");

        online.setForeground(
                new Color(126, 211, 133)
        );

        online.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        11
                )
        );

        JLabel version =
                new JLabel("Reservation System v2.0");

        version.setForeground(
                new Color(174, 183, 150)
        );

        version.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        10
                )
        );

        status.add(online);
        status.add(version);

        sidebar.add(
                status,
                BorderLayout.SOUTH
        );

        return sidebar;
    }

    private JButton sideButton(
            String text) {

        JButton button =
                new JButton(text);

        button.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        button.setBackground(
                OLIVE_DARK
        );

        button.setForeground(
                new Color(205, 211, 184)
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        11
                )
        );

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        return button;
    }

    private JPanel createHeader() {

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(
                WHITE
        );

        header.setBorder(
                new EmptyBorder(
                        22,
                        30,
                        20,
                        30
                )
        );

        JPanel titlePanel =
                new JPanel(
                        new GridLayout(2, 1)
                );

        titlePanel.setOpaque(false);

        JLabel title =
                new JLabel(
                        "Reservation Dashboard"
                );

        title.setForeground(TEXT);

        title.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        27
                )
        );

        JLabel subtitle =
                new JLabel(
                        "Manage rooms, guests and hotel reservations"
                );

        subtitle.setForeground(
                MUTED
        );

        subtitle.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        13
                )
        );

        titlePanel.add(title);
        titlePanel.add(subtitle);

        header.add(
                titlePanel,
                BorderLayout.WEST
        );

        JLabel date =
                new JLabel(
                        LocalDate.now().toString()
                );

        date.setForeground(
                OLIVE
        );

        date.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        13
                )
        );

        header.add(
                date,
                BorderLayout.EAST
        );

        return header;
    }

    private JPanel createMainContent() {

        JPanel main =
                new JPanel(
                        new BorderLayout(
                                18,
                                18
                        )
                );

        main.setBackground(
                CREAM
        );

        main.setBorder(
                new EmptyBorder(
                        20,
                        30,
                        15,
                        30
                )
        );

        main.add(
                createStats(),
                BorderLayout.NORTH
        );

        JPanel center =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                18,
                                0
                        )
                );

        center.setBackground(
                CREAM
        );

        center.add(
                createReservationPanel()
        );

        center.add(
                createBookingPanel()
        );

        main.add(
                center,
                BorderLayout.CENTER
        );

        return main;
    }

    private JPanel createStats() {

        JPanel stats =
                new JPanel(
                        new GridLayout(
                                1,
                                3,
                                18,
                                0
                        )
                );

        stats.setBackground(
                CREAM
        );

        availableLabel =
                new JLabel("0");

        bookedLabel =
                new JLabel("0");

        totalLabel =
                new JLabel("0");

        stats.add(
                statCard(
                        "AVAILABLE ROOMS",
                        availableLabel,
                        GREEN
                )
        );

        stats.add(
                statCard(
                        "BOOKED ROOMS",
                        bookedLabel,
                        RED
                )
        );

        stats.add(
                statCard(
                        "TOTAL ROOMS",
                        totalLabel,
                        OLIVE
                )
        );

        return stats;
    }

    private JPanel statCard(
            String title,
            JLabel value,
            Color color) {

        JPanel card =
                new JPanel(
                        new BorderLayout()
                );

        card.setBackground(
                WHITE
        );

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER
                        ),
                        new EmptyBorder(
                                15,
                                20,
                                15,
                                20
                        )
                )
        );

        JLabel label =
                new JLabel(title);

        label.setForeground(
                MUTED
        );

        label.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        10
                )
        );

        value.setForeground(color);

        value.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        28
                )
        );

        card.add(
                label,
                BorderLayout.NORTH
        );

        card.add(
                value,
                BorderLayout.CENTER
        );

        return card;
    }

    private JPanel createReservationPanel() {

        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );

        panel.setBackground(
                WHITE
        );

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER
                        ),
                        new EmptyBorder(
                                20,
                                20,
                                20,
                                20
                        )
                )
        );

        JLabel title =
                new JLabel(
                        "NEW RESERVATION"
                );

        title.setForeground(
                OLIVE
        );

        title.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        18
                )
        );

        panel.add(
                title,
                BorderLayout.NORTH
        );

        JPanel form =
                new JPanel(
                        new GridBagLayout()
                );

        form.setBackground(WHITE);

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1;

        gbc.insets =
                new Insets(
                        7,
                        4,
                        7,
                        4
                );

        nameField = createField();
        phoneField = createField();
        checkInField = createField();
        checkOutField = createField();
        bookingIdField = createField();

        roomTypeBox =
                createCombo(
                        new String[]{
                                "All",
                                "Standard",
                                "Deluxe",
                                "Suite"
                        }
                );

        roomNumberBox =
                createCombo(
                        new String[]{}
                );

        paymentBox =
                createCombo(
                        new String[]{
                                "Cash",
                                "Credit Card",
                                "Debit Card",
                                "JazzCash",
                                "Easypaisa",
                                "Bank Transfer"
                        }
                );

        addField(
                form,
                gbc,
                0,
                "Guest Name",
                nameField
        );

        addField(
                form,
                gbc,
                1,
                "Phone Number",
                phoneField
        );

        addField(
                form,
                gbc,
                2,
                "Room Category",
                roomTypeBox
        );

        addField(
                form,
                gbc,
                3,
                "Room Number",
                roomNumberBox
        );

        addField(
                form,
                gbc,
                4,
                "Check In",
                checkInField
        );

        addField(
                form,
                gbc,
                5,
                "Check Out",
                checkOutField
        );

        addField(
                form,
                gbc,
                6,
                "Payment Method",
                paymentBox
        );

        amountLabel =
                new JLabel(
                        "Total: Rs. 0"
                );

        amountLabel.setForeground(
                OLIVE
        );

        amountLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        16
                )
        );

        gbc.gridx = 1;
        gbc.gridy = 7;

        form.add(
                amountLabel,
                gbc
        );

        JButton book =
                mainButton(
                        "CONFIRM RESERVATION"
                );

        gbc.gridy = 8;
        gbc.ipady = 12;

        form.add(
                book,
                gbc
        );

        JScrollPane scroll =
                new JScrollPane(
                        form,
                        JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                        JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
                );

        scroll.setBorder(null);

        scroll.getVerticalScrollBar()
                .setUnitIncrement(16);

        panel.add(
                scroll,
                BorderLayout.CENTER
        );

        roomTypeBox.addActionListener(
                e -> searchRooms()
        );

        roomNumberBox.addActionListener(
                e -> updateAmount()
        );

        checkInField.addActionListener(
                e -> updateAmount()
        );

        checkOutField.addActionListener(
                e -> updateAmount()
        );

        book.addActionListener(
                e -> bookRoom()
        );

        return panel;
    }

    private JPanel createBookingPanel() {

        JPanel panel =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );

        panel.setBackground(
                WHITE
        );

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER
                        ),
                        new EmptyBorder(
                                20,
                                20,
                                20,
                                20
                        )
                )
        );

        JPanel top =
                new JPanel(
                        new BorderLayout()
                );

        top.setBackground(WHITE);

        JLabel title =
                new JLabel(
                        "BOOKING DETAILS"
                );

        title.setForeground(
                OLIVE
        );

        title.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        18
                )
        );

        JButton view =
                smallButton("VIEW");

        top.add(
                title,
                BorderLayout.WEST
        );

        top.add(
                view,
                BorderLayout.EAST
        );

        panel.add(
                top,
                BorderLayout.NORTH
        );

        JPanel search =
                new JPanel(
                        new BorderLayout(8, 0)
                );

        search.setBackground(WHITE);

        bookingIdField =
                createField();

        bookingIdField.setToolTipText(
                "Enter Booking ID"
        );

        JButton cancel =
                smallButton("CANCEL");

        search.add(
                bookingIdField,
                BorderLayout.CENTER
        );

        search.add(
                cancel,
                BorderLayout.EAST
        );

        panel.add(
                search,
                BorderLayout.SOUTH
        );

        outputArea =
                new JTextArea();

        outputArea.setEditable(false);
        outputArea.setLineWrap(false);

        outputArea.setBackground(
                new Color(
                        247,
                        248,
                        242
                )
        );

        outputArea.setForeground(
                TEXT
        );

        outputArea.setFont(
                new Font(
                        "Monospaced",
                        Font.PLAIN,
                        13
                )
        );

        outputArea.setBorder(
                new EmptyBorder(
                        15,
                        15,
                        15,
                        15
                )
        );

        JScrollPane scroll =
                new JScrollPane(
                        outputArea,
                        JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                        JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
                );

        scroll.setBorder(
                BorderFactory.createLineBorder(
                        BORDER
                )
        );

        scroll.getVerticalScrollBar()
                .setUnitIncrement(18);

        panel.add(
                scroll,
                BorderLayout.CENTER
        );

        view.addActionListener(
                e -> viewBooking()
        );

        cancel.addActionListener(
                e -> cancelBooking()
        );

        return panel;
    }

    private JTextField createField() {

        JTextField field =
                new JTextField();

        field.setPreferredSize(
                new Dimension(
                        230,
                        38
                )
        );

        field.setBackground(
                new Color(
                        250,
                        250,
                        246
                )
        );

        field.setForeground(TEXT);

        field.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        12
                )
        );

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER
                        ),
                        new EmptyBorder(
                                5,
                                9,
                                5,
                                9
                        )
                )
        );

        return field;
    }

    private JComboBox<String> createCombo(
            String[] items) {

        JComboBox<String> combo =
                new JComboBox<>(items);

        combo.setPreferredSize(
                new Dimension(
                        230,
                        38
                )
        );

        combo.setBackground(
                new Color(
                        250,
                        250,
                        246
                )
        );

        combo.setForeground(TEXT);

        combo.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        12
                )
        );

        return combo;
    }

    private void addField(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String labelText,
            JComponent component) {

        JLabel label =
                new JLabel(labelText);

        label.setForeground(TEXT);

        label.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        11
                )
        );

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.35;

        panel.add(
                label,
                gbc
        );

        gbc.gridx = 1;
        gbc.weightx = 0.65;

        panel.add(
                component,
                gbc
        );
    }

    private JButton mainButton(
            String text) {

        JButton button =
                new JButton(text);

        button.setBackground(
                OLIVE
        );

        button.setForeground(
                WHITE
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        11
                )
        );

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        return button;
    }

    private JButton smallButton(
            String text) {

        JButton button =
                new JButton(text);

        button.setBackground(
                OLIVE_DARK
        );

        button.setForeground(
                WHITE
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        10
                )
        );

        return button;
    }

    private JPanel createFooter() {

        JPanel footer =
                new JPanel(
                        new BorderLayout()
                );

        footer.setBackground(
                OLIVE_DARK
        );

        footer.setBorder(
                new EmptyBorder(
                        8,
                        30,
                        8,
                        30
                )
        );

        JLabel left =
                new JLabel(
                        "CodeAlpha Hotel • Reservation Management System"
                );

        left.setForeground(
                new Color(
                        203,
                        211,
                        179
                )
        );

        left.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        10
                )
        );

        JLabel right =
                new JLabel(
                        "Java Swing • OOP • File I/O"
                );

        right.setForeground(
                new Color(
                        211,
                        218,
                        157
                )
        );

        right.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        10
                )
        );

        footer.add(
                left,
                BorderLayout.WEST
        );

        footer.add(
                right,
                BorderLayout.EAST
        );

        return footer;
    }

    private void searchRooms() {

        if (roomTypeBox == null) {
            return;
        }

        String type =
                roomTypeBox
                        .getSelectedItem()
                        .toString();

        List<Room> rooms =
                hotelManager.searchRooms(type);

        roomNumberBox.removeAllItems();

        if (outputArea != null) {

            outputArea.setText(
                    "AVAILABLE ROOMS\n"
                            + "────────────────────────────────────\n\n"
            );

            for (Room room : rooms) {

                roomNumberBox.addItem(
                        String.valueOf(
                                room.getRoomNumber()
                        )
                );

                outputArea.append(
                        String.format(
                                "Room %-5d | %-10s | Rs. %,.0f / night%n",
                                room.getRoomNumber(),
                                room.getRoomType(),
                                room.getPrice()
                        )
                );
            }

            outputArea.append(
                    "\n"
                            + rooms.size()
                            + " room(s) available."
            );
        }

        updateAmount();
    }

    private void updateAmount() {

        if (roomNumberBox == null
                || roomNumberBox.getSelectedItem() == null) {

            amountLabel.setText(
                    "Total: Rs. 0"
            );

            return;
        }

        try {

            int roomNumber =
                    Integer.parseInt(
                            roomNumberBox
                                    .getSelectedItem()
                                    .toString()
                    );

            Room room =
                    hotelManager.findRoom(
                            roomNumber
                    );

            if (room == null) {
                return;
            }

            String checkIn =
                    checkInField
                            .getText()
                            .trim();

            String checkOut =
                    checkOutField
                            .getText()
                            .trim();

            if (!isValidDate(checkIn)
                    || !isValidDate(checkOut)) {

                amountLabel.setText(
                        "Total: Enter valid dates"
                );

                return;
            }

            LocalDate start =
                    LocalDate.parse(checkIn);

            LocalDate end =
                    LocalDate.parse(checkOut);

            long nights =
                    ChronoUnit.DAYS.between(
                            start,
                            end
                    );

            if (nights <= 0) {

                amountLabel.setText(
                        "Total: Invalid dates"
                );

                return;
            }

            double amount =
                    room.getPrice() * nights;

            amountLabel.setText(
                    "Total: Rs. "
                            + String.format(
                            "%,.2f",
                            amount
                    )
            );

        } catch (Exception e) {

            amountLabel.setText(
                    "Total: Rs. 0"
            );
        }
    }

    private void bookRoom() {

        String name =
                nameField
                        .getText()
                        .trim();

        String phone =
                phoneField
                        .getText()
                        .trim();

        String checkIn =
                checkInField
                        .getText()
                        .trim();

        String checkOut =
                checkOutField
                        .getText()
                        .trim();

        if (name.isEmpty()
                || phone.isEmpty()
                || checkIn.isEmpty()
                || checkOut.isEmpty()) {

            error(
                    "Please fill all required fields."
            );

            return;
        }

        if (!phone.matches("\\d{10,15}")) {

            error(
                    "Please enter a valid phone number."
            );

            return;
        }

        if (!isValidDate(checkIn)
                || !isValidDate(checkOut)) {

            error(
                    "Date must be in YYYY-MM-DD format."
            );

            return;
        }

        LocalDate start =
                LocalDate.parse(checkIn);

        LocalDate end =
                LocalDate.parse(checkOut);

        long nights =
                ChronoUnit.DAYS.between(
                        start,
                        end
                );

        if (nights <= 0) {

            error(
                    "Check-out must be after check-in."
            );

            return;
        }

        if (roomNumberBox.getSelectedItem()
                == null) {

            error(
                    "Please select an available room."
            );

            return;
        }

        int roomNumber =
                Integer.parseInt(
                        roomNumberBox
                                .getSelectedItem()
                                .toString()
                );

        String payment =
                paymentBox
                        .getSelectedItem()
                        .toString();

        Room room =
                hotelManager.findRoom(
                        roomNumber
                );

        if (room == null) {

            error(
                    "Room not found."
            );

            return;
        }

        double amount =
                room.getPrice() * nights;

        String message =
                "CONFIRM RESERVATION\n\n"
                        + "Guest: "
                        + name
                        + "\nRoom: "
                        + roomNumber
                        + " - "
                        + room.getRoomType()
                        + "\nCheck In: "
                        + checkIn
                        + "\nCheck Out: "
                        + checkOut
                        + "\nNights: "
                        + nights
                        + "\nPayment: "
                        + payment
                        + "\nTotal: Rs. "
                        + String.format(
                        "%,.2f",
                        amount
                );

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        message,
                        "CONFIRM PAYMENT",
                        JOptionPane.YES_NO_OPTION
                );

        if (confirm !=
                JOptionPane.YES_OPTION) {

            return;
        }

        try {

            Booking booking =
                    hotelManager.bookRoom(
                            name,
                            phone,
                            roomNumber,
                            checkIn,
                            checkOut,
                            (int) nights,
                            amount,
                            payment,
                            "PAID"
                    );

            bookingIdField.setText(
                    booking.getBookingId()
            );

            showBookingDetails(
                    booking,
                    "RESERVATION CONFIRMED"
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Reservation confirmed!\n\nBooking ID: "
                            + booking.getBookingId(),
                    "SUCCESS",
                    JOptionPane.INFORMATION_MESSAGE
            );

            searchRooms();
            updateStatistics();

        } catch (Exception e) {

            error(
                    e.getMessage()
            );
        }
    }

    private void viewBooking() {

        String id =
                bookingIdField
                        .getText()
                        .trim();

        if (id.isEmpty()) {

            error(
                    "Enter a Booking ID."
            );

            return;
        }

        Booking booking =
                hotelManager.findBooking(id);

        if (booking == null) {

            error(
                    "Booking not found."
            );

            return;
        }

        showBookingDetails(
                booking,
                "RESERVATION DETAILS"
        );
    }

    private void showBookingDetails(
            Booking booking,
            String heading) {

        outputArea.setText(
                heading
                        + "\n"
                        + "────────────────────────────────────\n\n"
                        + "Booking ID : "
                        + booking.getBookingId()
                        + "\nGuest      : "
                        + booking.getGuestName()
                        + "\nPhone      : "
                        + booking.getPhone()
                        + "\nRoom       : "
                        + booking.getRoomNumber()
                        + "\nCategory   : "
                        + booking.getRoomType()
                        + "\nCheck In   : "
                        + booking.getCheckIn()
                        + "\nCheck Out  : "
                        + booking.getCheckOut()
                        + "\nNights     : "
                        + booking.getNights()
                        + "\nAmount     : Rs. "
                        + String.format(
                        "%,.2f",
                        booking.getAmount()
                )
                        + "\nPayment    : "
                        + booking.getPaymentMethod()
                        + "\nStatus     : "
                        + booking.getPaymentStatus()
        );

        outputArea.setCaretPosition(0);
    }

    private void cancelBooking() {

        String id =
                bookingIdField
                        .getText()
                        .trim();

        if (id.isEmpty()) {

            error(
                    "Enter a Booking ID."
            );

            return;
        }

        Booking booking =
                hotelManager.findBooking(id);

        if (booking == null) {

            error(
                    "Booking not found."
            );

            return;
        }

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        "Cancel booking "
                                + id
                                + "?",
                        "CANCEL RESERVATION",
                        JOptionPane.YES_NO_OPTION
                );

        if (confirm !=
                JOptionPane.YES_OPTION) {

            return;
        }

        boolean cancelled =
                hotelManager.cancelBooking(id);

        if (cancelled) {

            outputArea.setText(
                    "RESERVATION CANCELLED\n"
                            + "────────────────────────────────────\n\n"
                            + "Booking ID : "
                            + id
                            + "\nRoom       : "
                            + booking.getRoomNumber()
                            + "\nStatus     : CANCELLED"
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Reservation cancelled successfully."
            );

            searchRooms();
            updateStatistics();

        } else {

            error(
                    "Unable to cancel reservation."
            );
        }
    }

    private void clearFields() {

        nameField.setText("");
        phoneField.setText("");
        checkInField.setText("");
        checkOutField.setText("");
        bookingIdField.setText("");

        roomTypeBox.setSelectedIndex(0);
        paymentBox.setSelectedIndex(0);

        outputArea.setText(
                "AVAILABLE ROOMS\n"
                        + "────────────────────────────────────\n\n"
        );

        searchRooms();
    }

    private void updateStatistics() {

        if (availableLabel == null) {
            return;
        }

        int total =
                hotelManager
                        .getRooms()
                        .size();

        int booked =
                hotelManager
                        .getBookings()
                        .size();

        int available =
                total - booked;

        availableLabel.setText(
                String.valueOf(
                        available
                )
        );

        bookedLabel.setText(
                String.valueOf(
                        booked
                )
        );

        totalLabel.setText(
                String.valueOf(
                        total
                )
        );
    }

    private boolean isValidDate(
            String date) {

        try {

            LocalDate.parse(date);

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    private void error(
            String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "CodeAlpha Hotel",
                JOptionPane.ERROR_MESSAGE
        );
    }

    public static void main(
            String[] args) {

        try {

            UIManager.setLookAndFeel(
                    UIManager
                            .getSystemLookAndFeelClassName()
            );

        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(
                () -> {

                    HotelBookingGUI gui =
                            new HotelBookingGUI();

                    gui.setVisible(true);
                }
        );
    }
}