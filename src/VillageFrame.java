import Building.*;
import Building.Cabins.*;
import Characters.Creatures.*;
import Characters.Creatures.Werewolves.Werewolf;
import Characters.Humanoids.*;
import Characters.SimulatorCharacter;
import Characters.SimulatorCharacter.Gender;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class VillageFrame extends JFrame {

    private static final Color BG_MAIN = new Color(242, 246, 250);
    private static final Color BG_CARD = Color.WHITE;
    private static final Color BG_HEADER = new Color(24, 58, 92);
    private static final Color ACCENT_RED = new Color(185, 38, 46);
    private static final Color ACCENT_GREEN = new Color(34, 120, 72);
    private static final Color TEXT_DARK = new Color(25, 35, 45);
    private static final Color TEXT_MUTED = new Color(95, 110, 125);

    private final SantaClaus santa = new SantaClaus();
    private final BellTower tower = new BellTower(30, Cleanliness.BON);
    private final MaleCabin maleCabin = new MaleCabin(40, 3, Cleanliness.CORRECT);
    private final FemaleCabin femaleCabin = new FemaleCabin(40, 3, Cleanliness.CORRECT);
    private final Enclosure enclosure = new Enclosure(60, 3, Cleanliness.MAUVAIS, false);
    private final Confectionery confectionery = new Confectionery(50, 5, Cleanliness.BON);
    private final Workshops workshop = new Workshops(100, 4, Cleanliness.CORRECT);
    private final Offices office = new Offices(35, 2, Cleanliness.BON);

    private final List<SimulatorBuilding> buildings = new ArrayList<>();
    private final List<SimulatorCharacter> characters = new ArrayList<>();

    private final JComboBox<SimulatorCharacter> characterBox = new JComboBox<>();
    private final JComboBox<SimulatorBuilding> fromBox = new JComboBox<>();
    private final JComboBox<SimulatorBuilding> toBox = new JComboBox<>();

    private final JPanel buildingsGrid = new JPanel(new GridLayout(0, 2, 12, 12));
    private final JTextArea eventLog = new JTextArea(4, 50);
    private final JLabel timeLabel = new JLabel();
    private final JLabel magicLabel = new JLabel();

    public VillageFrame() {
        super("Village du Père Noël");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1020, 680));

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(BG_MAIN);
        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(root);

        initData();
        initComponents(root);
        refreshView();

        pack();
        setLocationRelativeTo(null);
    }

    private void initData() {
        buildings.addAll(List.of(tower, maleCabin, femaleCabin, enclosure, confectionery, workshop, office));

        Lutin lutin = new Lutin("Pipo", Gender.M, "lutin", 120, 0, false, 50);
        Elf elf = new Elf("Elvina", Gender.F, "elfe postier", 200, 0, false, 40);
        ChildVisitor child = new ChildVisitor("Lea", Gender.F, "enfant", 8, 0, false, 20);
        MischieviousLutin prankster = new MischieviousLutin("Farceur", Gender.M, "lutin farceur", 90, 0, false, 30);
        Reindeer reindeer = new Reindeer("Rudolph", Gender.M, "renne", 6, 0, false, 60);
        Werewolf wolf = new Werewolf(
                "Fenrir", Gender.M, "lycanthrope",
                7, 0, false, 45,
                Werewolf.AgeCat.ADULT, 10, 0, Werewolf.Rank.BETA, 1, null
        );

        characters.addAll(List.of(lutin, elf, child, prankster, reindeer, wolf));

        maleCabin.welcomeCharacter(lutin);
        femaleCabin.welcomeCharacter(elf);
        enclosure.welcomeCharacter(reindeer);
        confectionery.welcomeCharacter(wolf);
        workshop.welcomeCharacter(prankster);
        office.welcomeCharacter(child);
    }

    private void initComponents(JPanel root) {
        // En-tête
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_HEADER);
        header.setBorder(new EmptyBorder(12, 16, 12, 16));

        JLabel title = new JLabel("Village du Père Noël");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(Color.WHITE);

        JPanel stats = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 0));
        stats.setOpaque(false);

        timeLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        timeLabel.setForeground(new Color(210, 230, 250));

        magicLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        magicLabel.setForeground(new Color(255, 220, 120));

        stats.add(timeLabel);
        stats.add(magicLabel);

        header.add(title, BorderLayout.WEST);
        header.add(stats, BorderLayout.EAST);
        root.add(header, BorderLayout.NORTH);

        // Centre : cartes des bâtiments + journal en bas
        JPanel centerPanel = new JPanel(new BorderLayout(0, 10));
        centerPanel.setOpaque(false);

        buildingsGrid.setOpaque(false);
        JScrollPane cardsScroll = new JScrollPane(buildingsGrid);
        cardsScroll.setBorder(null);
        cardsScroll.getViewport().setBackground(BG_MAIN);
        cardsScroll.getVerticalScrollBar().setUnitIncrement(16);

        eventLog.setEditable(false);
        eventLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
        eventLog.setBackground(BG_CARD);
        eventLog.setForeground(TEXT_DARK);
        eventLog.setBorder(new EmptyBorder(8, 10, 8, 10));

        JScrollPane logScroll = new JScrollPane(eventLog);
        logScroll.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(new Color(210, 218, 226), 1, true), "Journal"));

        centerPanel.add(cardsScroll, BorderLayout.CENTER);
        centerPanel.add(logScroll, BorderLayout.SOUTH);
        root.add(centerPanel, BorderLayout.CENTER);

        // Barre d'actions
        for (SimulatorCharacter c : characters) characterBox.addItem(c);
        for (SimulatorBuilding b : buildings) {
            fromBox.addItem(b);
            toBox.addItem(b);
        }

        characterBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof SimulatorCharacter c) {
                    setText(c.getName() + " (" + c.getRace() + ")");
                }
                return this;
            }
        });

        ListCellRenderer<? super SimulatorBuilding> buildingRenderer = new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof SimulatorBuilding b) {
                    setText(b.getClass().getSimpleName());
                }
                return this;
            }
        };
        fromBox.setRenderer(buildingRenderer);
        toBox.setRenderer(buildingRenderer);

        JButton moveBtn = createButton("Déplacer", ACCENT_RED);
        moveBtn.addActionListener(e -> moveSelectedCharacter());

        JButton cleanBtn = createButton("Nettoyer", ACCENT_GREEN);
        cleanBtn.addActionListener(e -> cleanSelectedBuilding());

        JButton nextTurnBtn = createButton("Tour suivant (+1h)", BG_HEADER);
        nextTurnBtn.addActionListener(e -> nextTurn());

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        controls.setBackground(BG_CARD);
        controls.setBorder(new CompoundBorderLite());

        controls.add(new JLabel("Personnage :"));
        controls.add(characterBox);
        controls.add(new JLabel("De :"));
        controls.add(fromBox);
        controls.add(new JLabel("Vers :"));
        controls.add(toBox);
        controls.add(moveBtn);
        controls.add(cleanBtn);
        controls.add(nextTurnBtn);

        root.add(controls, BorderLayout.SOUTH);
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setBorder(new EmptyBorder(7, 12, 7, 12));
        return btn;
    }

    private void moveSelectedCharacter() {
        SimulatorCharacter c = (SimulatorCharacter) characterBox.getSelectedItem();
        SimulatorBuilding from = (SimulatorBuilding) fromBox.getSelectedItem();
        SimulatorBuilding to = (SimulatorBuilding) toBox.getSelectedItem();
        try {
            santa.moveCharacter(c, from, to);
            log(c.getName() + " déplacé vers " + to.getClass().getSimpleName() + ".");
            refreshView();
        } catch (InvalidActionException ex) {
            log("Erreur : " + ex.getMessage());
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Déplacement impossible", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void cleanSelectedBuilding() {
        SimulatorBuilding target = (SimulatorBuilding) toBox.getSelectedItem();
        Cleanliness before = target.getCleanliness();
        santa.askCleanService(target);
        if (target.getCleanliness() != before) {
            log(target.getClass().getSimpleName() + " nettoyé (" + target.getCleanliness() + ").");
        } else {
            log("Nettoyage refusé pour " + target.getClass().getSimpleName() + ".");
        }
        refreshView();
    }

    private void nextTurn() {
        tower.updateTime(60);
        workshop.work();
        log("Tour suivant -> " + tower.getTime() + ", travail à l'atelier effectué.");
        refreshView();
    }

    private void log(String message) {
        eventLog.append("• " + message + "\n");
        eventLog.setCaretPosition(eventLog.getDocument().getLength());
    }

    private void refreshView() {
        SimulatorBuilding[] arr = buildings.toArray(new SimulatorBuilding[0]);
        int magic = tower.countMagicLevel(arr);
        timeLabel.setText("Heure : " + tower.getTime());
        magicLabel.setText("Magie : " + magic);

        buildingsGrid.removeAll();
        for (SimulatorBuilding b : buildings) {
            buildingsGrid.add(createBuildingCard(b));
        }
        buildingsGrid.revalidate();
        buildingsGrid.repaint();
    }

    private JPanel createBuildingCard(SimulatorBuilding b) {
        JPanel card = new JPanel(new BorderLayout(0, 6));
        card.setBackground(BG_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(210, 218, 226), 1, true),
                new EmptyBorder(10, 12, 10, 12)
        ));

        JLabel nameLbl = new JLabel(b.getClass().getSimpleName());
        nameLbl.setFont(new Font("SansSerif", Font.BOLD, 14));
        nameLbl.setForeground(TEXT_DARK);

        JLabel cleanLbl = new JLabel(b.getCleanliness().name());
        cleanLbl.setFont(new Font("SansSerif", Font.BOLD, 11));
        cleanLbl.setForeground(cleanColor(b.getCleanliness()));

        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setOpaque(false);
        topRow.add(nameLbl, BorderLayout.WEST);
        topRow.add(cleanLbl, BorderLayout.EAST);

        JLabel metaLbl = new JLabel(
                b.getArea() + " m²  •  " + b.getCurrentCapacity() + " / " + b.getMaxCapacity() + " place(s)"
        );
        metaLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        metaLbl.setForeground(TEXT_MUTED);

        JPanel headerBox = new JPanel(new BorderLayout(0, 2));
        headerBox.setOpaque(false);
        headerBox.add(topRow, BorderLayout.NORTH);
        headerBox.add(metaLbl, BorderLayout.SOUTH);

        JPanel charsPanel = new JPanel();
        charsPanel.setLayout(new BoxLayout(charsPanel, BoxLayout.Y_AXIS));
        charsPanel.setOpaque(false);

        SimulatorCharacter[] presents = b.getPresentCharacters();
        int count = b.getCurrentCapacity();
        if (count == 0) {
            JLabel emptyLbl = new JLabel("Aucun personnage");
            emptyLbl.setFont(new Font("SansSerif", Font.ITALIC, 12));
            emptyLbl.setForeground(TEXT_MUTED);
            charsPanel.add(emptyLbl);
        } else {
            for (int i = 0; i < count; i++) {
                SimulatorCharacter c = presents[i];
                JLabel cLbl = new JLabel("– " + c.getName() + " (" + c.getRace() + ") • magie " + c.getMagic());
                cLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
                cLbl.setForeground(TEXT_DARK);
                charsPanel.add(cLbl);
            }
        }

        card.add(headerBox, BorderLayout.NORTH);
        card.add(charsPanel, BorderLayout.CENTER);
        return card;
    }

    private Color cleanColor(Cleanliness c) {
        return switch (c) {
            case BON -> ACCENT_GREEN;
            case CORRECT -> new Color(180, 115, 10);
            case MAUVAIS -> ACCENT_RED;
        };
    }

    private static class CompoundBorderLite extends javax.swing.border.CompoundBorder {
        CompoundBorderLite() {
            super(new LineBorder(new Color(210, 218, 226), 1, true), new EmptyBorder(4, 6, 4, 6));
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new VillageFrame().setVisible(true));
    }
}