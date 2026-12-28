import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.*;
import java.util.*;
import java.util.List;

/**
 * ॐ  JYOTISH BHAVISHYA  -  Vedic Astrology (Entertainment) App
 * Java Swing | Eclipse ready | Save file encoding as UTF-8 (Hindi text)
 *
 * NOTE: Predictions are generated from your name + birth details using
 * numerology-style formulas and a seeded random generator. It is for fun
 * and cultural entertainment only - not real prediction of your life.
 */
public class JyotishApp extends JFrame {

    // ---------- Theme ----------
    static final Color MAROON = new Color(92, 15, 15);
    static final Color DEEP   = new Color(50, 6, 6);
    static final Color SAFFRON = new Color(255, 153, 51);
    static final Color GOLD   = new Color(255, 215, 120);
    static final Color CREAM  = new Color(255, 244, 214);

    static final String FONT = pickFont();

    static String pickFont() {
        String[] c = {"Nirmala UI", "Mangal", "Noto Sans Devanagari", "Lohit Devanagari", "Arial Unicode MS"};
        Set<String> have = new HashSet<>(Arrays.asList(
                GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames()));
        for (String f : c) if (have.contains(f)) return f;
        return "Dialog";
    }

    // ---------- Rashi data (Vedic / sidereal approx. dates) ----------
    static final String[] RASHI_EN = {"Aries (Mesha)", "Taurus (Vrishabha)", "Gemini (Mithuna)", "Cancer (Karka)",
            "Leo (Simha)", "Virgo (Kanya)", "Libra (Tula)", "Scorpio (Vrishchika)", "Sagittarius (Dhanu)",
            "Capricorn (Makara)", "Aquarius (Kumbha)", "Pisces (Meena)"};
    static final String[] RASHI_HI = {"मेष", "वृषभ", "मिथुन", "कर्क", "सिंह", "कन्या", "तुला", "वृश्चिक", "धनु", "मकर", "कुंभ", "मीन"};
    static final String[] RULER = {"Mars (मंगल)", "Venus (शुक्र)", "Mercury (बुध)", "Moon (चंद्र)", "Sun (सूर्य)", "Mercury (बुध)",
            "Venus (शुक्र)", "Mars (मंगल)", "Jupiter (गुरु)", "Saturn (शनि)", "Saturn (शनि)", "Jupiter (गुरु)"};
    static final String[] COLOR = {"Red", "White", "Green", "Silver", "Gold", "Green", "Pink", "Maroon", "Yellow", "Blue", "Black", "Saffron"};
    static final String[] DAY = {"Tuesday", "Friday", "Wednesday", "Monday", "Sunday", "Wednesday", "Friday", "Tuesday", "Thursday", "Saturday", "Saturday", "Thursday"};
    static final String[] MANTRA = {"ॐ क्रां क्रीं क्रौं सः भौमाय नमः", "ॐ शुं शुक्राय नमः", "ॐ बुं बुधाय नमः", "ॐ सों सोमाय नमः",
            "ॐ घृणि सूर्याय नमः", "ॐ बुं बुधाय नमः", "ॐ शुं शुक्राय नमः", "ॐ अं अंगारकाय नमः", "ॐ बृं बृहस्पतये नमः",
            "ॐ शं शनैश्चराय नमः", "ॐ शं शनैश्चराय नमः", "ॐ बृं बृहस्पतये नमः"};
    static final int[] START = {114, 213, 314, 414, 515, 615, 716, 817, 917, 1018, 1117, 1216};
    static final int[] START_RASHI = {9, 10, 11, 0, 1, 2, 3, 4, 5, 6, 7, 8};

    static final String[][] JOBS = {
            {"Army / Police Officer", "Surgeon", "Engineer", "Sportsperson", "Fire & Defence Services"},
            {"Artist / Musician", "Banker", "Fashion & Luxury Business", "Hotelier", "Actor"},
            {"Writer / Journalist", "Teacher", "Software Developer", "Trader", "Commentator"},
            {"Doctor / Nurse", "Hotel & Food Business", "Psychologist", "Dairy / Water Business", "Counselor"},
            {"Politician / Administrator", "IAS / Government Officer", "Director / CEO", "Judge", "Temple Trustee"},
            {"Chartered Accountant", "Researcher", "Pharmacist", "Data Analyst", "Editor"},
            {"Lawyer / Judge", "Diplomat", "Interior Designer", "Film Maker", "Mediator"},
            {"Detective / Investigator", "Scientist", "Surgeon", "Mining / Chemical Industry", "Spy Agency"},
            {"Professor / Guru", "Priest / Spiritual Leader", "Airline Pilot", "Advisor / Consultant", "Travel Business"},
            {"Builder / Contractor", "Farmer / Land Owner", "Industrialist", "Civil Servant", "Mining Engineer"},
            {"Astrologer", "Scientist / Inventor", "IT Professional", "Social Worker", "Aviation"},
            {"Yoga Teacher / Healer", "Poet / Filmmaker", "Shipping & Marine", "Pharmacist", "Charity Founder"}};

    static final String[] MARRIAGE = {"Arranged Marriage (Vivah by family blessings)",
            "Love Marriage (Prem Vivah)", "Love-cum-Arranged Marriage", "Late Marriage (after 30, very stable)",
            "Inter-caste / Inter-community Marriage", "Marriage in a distant city / abroad", "Early Marriage with strong family support",
            "Marriage through a mutual friend or colleague"};

    static final String[] BRIDE = {"Aditi", "Anjali", "Ananya", "Bhavna", "Chitra", "Deepika", "Divya", "Gayatri", "Ishita", "Jaya",
            "Kavya", "Kiran", "Lakshmi", "Madhuri", "Meera", "Nandini", "Neha", "Pooja", "Priya", "Radha", "Riya", "Sakshi",
            "Sarita", "Savitri", "Sita", "Shreya", "Tanvi", "Uma", "Vidya", "Yashoda"};
    static final String[] GROOM = {"Aarav", "Abhishek", "Aditya", "Arjun", "Bharat", "Chirag", "Dev", "Gaurav", "Harsh", "Ishaan",
            "Karan", "Krishna", "Lakshman", "Manish", "Mohan", "Naveen", "Om", "Pranav", "Rahul", "Rajesh", "Rohan", "Sachin",
            "Shiv", "Suresh", "Tarun", "Uday", "Vikram", "Vishal", "Yash", "Yogesh"};

    static final String[][] QUOTES = {
            {"कर्मण्येवाधिकारस्ते मा फलेषु कदाचन।", "You have the right to action alone, never to its fruits. — Bhagavad Gita 2.47"},
            {"यदा यदा हि धर्मस्य ग्लानिर्भवति भारत।", "Whenever righteousness declines, I manifest myself. — Bhagavad Gita 4.7"},
            {"सत्यमेव जयते।", "Truth alone triumphs. — Mundaka Upanishad"},
            {"वसुधैव कुटुम्बकम्।", "The whole world is one family. — Maha Upanishad"},
            {"असतो मा सद्गमय। तमसो मा ज्योतिर्गमय।", "Lead me from untruth to truth, from darkness to light. — Brihadaranyaka Upanishad"},
            {"उद्धरेदात्मनात्मानं नात्मानमवसादयेत्।", "Lift yourself by your own self; never let yourself down. — Bhagavad Gita 6.5"},
            {"ॐ त्र्यम्बकं यजामहे सुगन्धिं पुष्टिवर्धनम्।", "We worship the three-eyed Lord who nourishes all. — Maha Mrityunjaya Mantra"},
            {"योगः कर्मसु कौशलम्।", "Yoga is skill in action. — Bhagavad Gita 2.50"},
            {"श्रद्धावान् लभते ज्ञानम्।", "The faithful one attains wisdom. — Bhagavad Gita 4.39"},
            {"सर्वे भवन्तु सुखिनः सर्वे सन्तु निरामयाः।", "May all be happy, may all be free from illness."}};

    // ---------- UI ----------
    JTextField nameField = new JTextField(16);
    JComboBox<Integer> dayBox = new JComboBox<>();
    JComboBox<String> monthBox = new JComboBox<>(new String[]{"January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"});
    JComboBox<Integer> yearBox = new JComboBox<>();
    JComboBox<String> genderBox = new JComboBox<>(new String[]{"Male (पुरुष)", "Female (स्त्री)"});
    JComboBox<String> timeBox = new JComboBox<>(new String[]{"Morning (सुबह)", "Afternoon (दोपहर)", "Evening (शाम)", "Night (रात)"});
    JTextField placeField = new JTextField(16);
    JEditorPane result = new JEditorPane("text/html", "");
    JLabel quoteHi = new JLabel("", SwingConstants.CENTER);
    JLabel quoteEn = new JLabel("", SwingConstants.CENTER);
    int quoteIdx = 0;

    public JyotishApp() {
        super("ॐ Jyotish Bhavishya - ज्योतिष भविष्य");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1050, 760);
        setLocationRelativeTo(null);

        JPanel root = new GradientPanel();
        root.setLayout(new BorderLayout(10, 10));
        root.setBorder(new EmptyBorder(12, 14, 12, 14));
        setContentPane(root);

        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildCenter(), BorderLayout.CENTER);
        root.add(buildFooter(), BorderLayout.SOUTH);

        showQuote();
        new javax.swing.Timer(6000, e -> { quoteIdx = (quoteIdx + 1) % QUOTES.length; showQuote(); }).start();

        result.setText(welcomeHtml());
    }

    JPanel buildHeader() {
        JPanel p = new JPanel(new GridLayout(3, 1));
        p.setOpaque(false);
        JLabel om = new JLabel("ॐ", SwingConstants.CENTER);
        om.setFont(new Font(FONT, Font.BOLD, 54));
        om.setForeground(SAFFRON);
        JLabel t = new JLabel("॥ श्री गणेशाय नमः ॥  ज्योतिष भविष्य  ॥ जय श्री राम ॥", SwingConstants.CENTER);
        t.setFont(new Font(FONT, Font.BOLD, 24));
        t.setForeground(GOLD);
        JLabel s = new JLabel("Vedic Astrology  •  Kundli  •  Bhavishyaphal   (for entertainment & devotion)", SwingConstants.CENTER);
        s.setFont(new Font(FONT, Font.ITALIC, 14));
        s.setForeground(CREAM);
        p.add(om); p.add(t); p.add(s);
        return p;
    }

    JComponent buildCenter() {
        JPanel left = new JPanel(new GridBagLayout());
        left.setBackground(CREAM);
        left.setBorder(new CompoundBorder(new LineBorder(SAFFRON, 3, true), new EmptyBorder(14, 14, 14, 14)));

        for (int i = 1; i <= 31; i++) dayBox.addItem(i);
        int cy = LocalDate.now().getYear();
        for (int y = cy; y >= 1920; y--) yearBox.addItem(y);
        dayBox.setSelectedItem(15); yearBox.setSelectedItem(2000);

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 4, 5, 4);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        JLabel h = new JLabel("🕉 जन्म विवरण / Birth Details", SwingConstants.CENTER);
        h.setFont(new Font(FONT, Font.BOLD, 18)); h.setForeground(MAROON);
        left.add(h, g);

        g.gridwidth = 1;
        addRow(left, g, 1, "नाम / Name", nameField);
        addRow(left, g, 2, "जन्म दिन / Day", dayBox);
        addRow(left, g, 3, "माह / Month", monthBox);
        addRow(left, g, 4, "वर्ष / Year", yearBox);
        addRow(left, g, 5, "लिंग / Gender", genderBox);
        addRow(left, g, 6, "जन्म समय / Time", timeBox);
        addRow(left, g, 7, "जन्म स्थान / Place", placeField);

        JButton go = new JButton("🔱 भविष्यफल देखें / Reveal Destiny");
        go.setFont(new Font(FONT, Font.BOLD, 16));
        go.setBackground(MAROON); go.setForeground(GOLD); go.setFocusPainted(false);
        go.setBorder(new CompoundBorder(new LineBorder(GOLD, 2, true), new EmptyBorder(10, 14, 10, 14)));
        go.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        go.addActionListener(e -> predict());
        g.gridx = 0; g.gridy = 8; g.gridwidth = 2; g.insets = new Insets(18, 4, 4, 4);
        left.add(go, g);

        result.setEditable(false);
        result.setOpaque(false);
        JScrollPane sp = new JScrollPane(result);
        sp.setBorder(new CompoundBorder(new LineBorder(SAFFRON, 3, true), new EmptyBorder(4, 4, 4, 4)));
        sp.getViewport().setBackground(CREAM);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, sp);
        split.setDividerLocation(340);
        split.setOpaque(false);
        split.setBorder(null);
        return split;
    }

    void addRow(JPanel p, GridBagConstraints g, int row, String label, JComponent c) {
        g.gridy = row; g.gridwidth = 1; g.gridx = 0; g.insets = new Insets(5, 4, 5, 4);
        JLabel l = new JLabel(label);
        l.setFont(new Font(FONT, Font.BOLD, 13)); l.setForeground(MAROON);
        p.add(l, g);
        g.gridx = 1;
        c.setFont(new Font(FONT, Font.PLAIN, 13));
        p.add(c, g);
    }

    JPanel buildFooter() {
        JPanel p = new JPanel(new GridLayout(2, 1));
        p.setOpaque(false);
        p.setBorder(new MatteBorder(2, 0, 0, 0, SAFFRON));
        quoteHi.setFont(new Font(FONT, Font.BOLD, 18)); quoteHi.setForeground(GOLD);
        quoteEn.setFont(new Font(FONT, Font.ITALIC, 13)); quoteEn.setForeground(CREAM);
        p.add(quoteHi); p.add(quoteEn);
        return p;
    }

    void showQuote() {
        quoteHi.setText(QUOTES[quoteIdx][0]);
        quoteEn.setText(QUOTES[quoteIdx][1]);
    }

    // ---------- Prediction engine ----------
    void predict() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "कृपया अपना नाम दर्ज करें.\nPlease enter your name.");
            return;
        }
        LocalDate dob;
        try {
            dob = LocalDate.of((Integer) yearBox.getSelectedItem(), monthBox.getSelectedIndex() + 1,
                    (Integer) dayBox.getSelectedItem());
        } catch (DateTimeException ex) {
            JOptionPane.showMessageDialog(this, "Invalid date! (अमान्य तिथि)");
            return;
        }
        LocalDate today = LocalDate.now();
        if (dob.isAfter(today)) {
            JOptionPane.showMessageDialog(this, "Birth date cannot be in the future.");
            return;
        }
        boolean male = genderBox.getSelectedIndex() == 0;
        String place = placeField.getText().trim();
        int age = Period.between(dob, today).getYears();
        int birthYear = dob.getYear();

        int rashi = rashiOf(dob);
        int lifePath = reduce(dob.getYear() + dob.getMonthValue() + dob.getDayOfMonth());
        int nameNo = reduce(nameValue(name));

        long seed = (name.toLowerCase().hashCode() * 31L + dob.toEpochDay()) * 31L + genderBox.getSelectedIndex()
                + timeBox.getSelectedIndex() * 7L + place.toLowerCase().hashCode();
        Random r = new Random(seed);

        // Success years
        List<Integer> success = new ArrayList<>();
        int base = Math.max(age + 1, 22);
        int yr = birthYear + base + r.nextInt(4);
        for (int i = 0; i < 3; i++) { success.add(yr); yr += 4 + r.nextInt(6); }
        int peak = success.get(1);

        // Occupation
        String[] jobs = JOBS[rashi];
        String job1 = jobs[r.nextInt(jobs.length)];
        String job2 = jobs[r.nextInt(jobs.length)];

        // Marriage
        String mType = MARRIAGE[r.nextInt(MARRIAGE.length)];
        int mAge = Math.max(age + 1, 22 + r.nextInt(9));
        int mYear = birthYear + mAge;
        String spouse = male ? BRIDE[r.nextInt(BRIDE.length)] : GROOM[r.nextInt(GROOM.length)];
        String spouse2 = male ? BRIDE[r.nextInt(BRIDE.length)] : GROOM[r.nextInt(GROOM.length)];
        String[] dir = {"North", "South", "East", "West", "North-East", "South-West"};
        String direction = dir[r.nextInt(dir.length)];

        // Ayush Yog (longevity indication - symbolic)
        int lo = 76 + r.nextInt(8);
        int hi = lo + 6 + r.nextInt(6);
        if (hi <= age + 5) { lo = age + 20; hi = lo + 10; }
        String ayu = (lo >= 85) ? "अति दीर्घायु (Exceptionally long life)" : "दीर्घायु (Long life)";

        int luckyNum = (lifePath + nameNo) % 9 + 1;

        StringBuilder h = new StringBuilder();
        h.append("<html><body style='font-family:\"").append(FONT).append("\"; background:#fff4d6; color:#3a0a0a; margin:10px;'>");
        h.append("<h1 style='color:#a00000; text-align:center;'>ॐ ").append(esc(name)).append(" की जन्म-पत्रिका ॐ</h1>");
        h.append("<p style='text-align:center; color:#b35900;'><i>Age: ").append(age).append(" yrs &nbsp;|&nbsp; DOB: ")
                .append(dob).append(place.isEmpty() ? "" : " &nbsp;|&nbsp; " + esc(place)).append("</i></p><hr>");

        h.append(sec("🌙 राशि / Zodiac & Planets"));
        h.append("<p><b>Rashi:</b> ").append(RASHI_HI[rashi]).append(" – ").append(RASHI_EN[rashi])
                .append("<br><b>Ruling Planet:</b> ").append(RULER[rashi])
                .append("<br><b>Life Path No.:</b> ").append(lifePath).append(" &nbsp; <b>Name No.:</b> ").append(nameNo)
                .append(" &nbsp; <b>Lucky No.:</b> ").append(luckyNum)
                .append("<br><b>Lucky Colour:</b> ").append(COLOR[rashi]).append(" &nbsp; <b>Lucky Day:</b> ").append(DAY[rashi])
                .append("<br><b>Beej Mantra:</b> ").append(MANTRA[rashi]).append("</p>");

        h.append(sec("🏆 सफलता वर्ष / Success Years"));
        h.append("<p>Key turning points: <b>").append(success.get(0)).append("</b>, <b>").append(success.get(1))
                .append("</b> and <b>").append(success.get(2)).append("</b>.<br>Your <b>peak golden year</b> is <b>")
                .append(peak).append("</b> – ").append(peak - today.getYear() > 0 ? "in " + (peak - today.getYear()) + " years." : "already blessed!")
                .append("</p>");

        h.append(sec("💼 संभावित व्यवसाय / Probable Occupation"));
        h.append("<p>Primary: <b>").append(job1).append("</b><br>Secondary: <b>").append(job2).append("</b></p>");

        h.append(sec("💍 विवाह योग / Marriage Prediction"));
        h.append("<p><b>Type:</b> ").append(mType)
                .append("<br><b>Probable year:</b> ").append(mYear).append(" (age ").append(mAge).append(")")
                .append("<br><b>Future ").append(male ? "wife" : "husband").append("'s name:</b> ")
                .append(spouse).append(" (or ").append(spouse2).append(")")
                .append("<br><b>Starting letter:</b> ").append(spouse.charAt(0))
                .append("<br><b>Direction of partner's home:</b> ").append(direction).append("</p>");

        h.append(sec("🔱 आयु योग / Ayush Yog (Longevity indication)"));
        h.append("<p>").append(ayu).append("<br>Indicative span: <b>").append(lo).append(" – ").append(hi)
                .append(" years</b> (around the years <b>").append(birthYear + lo).append(" – ").append(birthYear + hi).append("</b>)")
                .append("<br><i>Chant the Maha Mrityunjaya Mantra for health &amp; protection:</i><br>")
                .append("ॐ त्र्यम्बकं यजामहे सुगन्धिं पुष्टिवर्धनम् । उर्वारुकमिव बन्धनान्मृत्योर्मुक्षीय माऽमृतात् ॥</p>");

        h.append("<hr><p style='text-align:center; color:#a00000;'><b>॥ कर्म ही पूजा है ॥</b><br>"
                + "<i>\"Karma is worship – your actions shape your destiny more than any star.\"</i></p>");
        h.append("<p style='text-align:center; font-size:10px; color:#777;'>⚠ For entertainment only. These results are "
                + "generated from a formula and are not a real prediction. Your future is in your own hands.</p>");
        h.append("</body></html>");
        result.setText(h.toString());
        result.setCaretPosition(0);
    }

    static String sec(String t) {
        return "<h3 style='color:#8a1c00; background:#ffe0a8; padding:4px;'>" + t + "</h3>";
    }

    static String esc(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    static int rashiOf(LocalDate d) {
        int md = d.getMonthValue() * 100 + d.getDayOfMonth();
        int res = 8; // before Jan 14 -> Dhanu
        for (int i = 0; i < START.length; i++) if (md >= START[i]) res = START_RASHI[i];
        return res;
    }

    static int reduce(int n) {
        while (n > 9) { int s = 0; while (n > 0) { s += n % 10; n /= 10; } n = s; }
        return n == 0 ? 9 : n;
    }

    static int nameValue(String name) {
        int s = 0;
        for (char c : name.toUpperCase().toCharArray()) if (c >= 'A' && c <= 'Z') s += (c - 'A') % 9 + 1;
        return s;
    }

    String welcomeHtml() {
        return "<html><body style='font-family:\"" + FONT + "\"; text-align:center; background:#fff4d6; color:#5c0f0f;'>"
                + "<h1 style='color:#a00000;'>🙏 नमस्ते / Namaste 🙏</h1>"
                + "<h2>॥ ॐ गं गणपतये नमः ॥</h2>"
                + "<p>Enter your birth details on the left and press<br><b>“भविष्यफल देखें”</b> to reveal your Kundli.</p>"
                + "<p><i>\"योगः कर्मसु कौशलम्\"</i><br>Excellence in action is Yoga.</p>"
                + "</body></html>";
    }

    // ---------- Gradient background ----------
    static class GradientPanel extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setPaint(new GradientPaint(0, 0, DEEP, 0, getHeight(), MAROON));
            g.fillRect(0, 0, getWidth(), getHeight());
            g.setColor(new Color(255, 153, 51, 28));
            g.setFont(new Font(FONT, Font.BOLD, 420));
            FontMetrics fm = g.getFontMetrics();
            g.drawString("ॐ", (getWidth() - fm.stringWidth("ॐ")) / 2, getHeight() / 2 + 150);
            g.setColor(GOLD);
            g.setStroke(new BasicStroke(3));
            g.drawRect(4, 4, getWidth() - 9, getHeight() - 9);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JyotishApp().setVisible(true));
    }
}
