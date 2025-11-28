package HomeWork;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.util.Hashtable;

public class RGB extends JFrame {

    private JSlider rSlider, gSlider, bSlider;
    private JTextField rField, gField, bField, hexField;
    private JPanel previewPanel;

    public RGB() {
        super("RGB 색상 배합기 - Color Mixer (JSlider + ChangeListener)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(12, 12, 12, 12));

        // 미리보기 영역 (Center)
        previewPanel = new JPanel(new GridBagLayout());
        previewPanel.setPreferredSize(new Dimension(520, 260));
        previewPanel.setBorder(BorderFactory.createTitledBorder("미리보기 (Preview)"));
        JLabel previewText = new JLabel("Preview");
        previewText.setFont(previewText.getFont().deriveFont(Font.BOLD, 24f));
        previewPanel.add(previewText);
        add(previewPanel, BorderLayout.CENTER);

        // 컨트롤 영역 (South)
        JPanel controls = new JPanel(new BorderLayout(8, 8));
        controls.setBorder(BorderFactory.createTitledBorder("RGB 조절"));
        controls.add(buildSlidersPanel(), BorderLayout.CENTER);
        controls.add(buildHexPanel(), BorderLayout.SOUTH);
        add(controls, BorderLayout.SOUTH);

        // 초기값 설정 및 페인트
        setRGB(128, 128, 128);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel buildSlidersPanel() {
        // 각 행: [라벨][슬라이더][값 표시 필드]
        JPanel panel = new JPanel(new GridLayout(3, 1, 8, 8));

        rSlider = createRGBSlider(128);
        gSlider = createRGBSlider(128);
        bSlider = createRGBSlider(128);

        rField = createValueField();
        gField = createValueField();
        bField = createValueField();

        panel.add(row("R", rSlider, rField));
        panel.add(row("G", gSlider, gField));
        panel.add(row("B", bSlider, bField));

        // 값 변경 시 즉시 반영 (ChangeListener)
        ChangeListener listener = new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                updateColor();
            }
        };
        rSlider.addChangeListener(listener);
        gSlider.addChangeListener(listener);
        bSlider.addChangeListener(listener);

        return panel;
    }

    private JPanel row(String name, JSlider slider, JTextField field) {
        JPanel row = new JPanel(new BorderLayout(8, 8));

        JLabel label = new JLabel(name);
        label.setPreferredSize(new Dimension(24, 24));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 16f));
        row.add(label, BorderLayout.WEST);

        row.add(slider, BorderLayout.CENTER);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        right.add(field);
        row.add(right, BorderLayout.EAST);

        return row;
    }

    private JTextField createValueField() {
        JTextField tf = new JTextField(3);
        tf.setEditable(false);
        tf.setHorizontalAlignment(JTextField.CENTER);
        tf.setFont(tf.getFont().deriveFont(Font.BOLD, 14f));
        return tf;
    }

    private JSlider createRGBSlider(int initial) {
        JSlider slider = new JSlider(0, 255, initial);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.setMajorTickSpacing(51); // 0, 51, 102, 153, 204, 255
        slider.setMinorTickSpacing(17);

        // 보기 좋은 라벨 맵(선택)
        Hashtable<Integer, JLabel> labelTable = new Hashtable<>();
        labelTable.put(0, new JLabel("0"));
        labelTable.put(51, new JLabel("51"));
        labelTable.put(102, new JLabel("102"));
        labelTable.put(153, new JLabel("153"));
        labelTable.put(204, new JLabel("204"));
        labelTable.put(255, new JLabel("255"));
        slider.setLabelTable(labelTable);

        return slider;
    }

    private JPanel buildHexPanel() {
        JPanel south = new JPanel(new BorderLayout(8, 0));
        JPanel codePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));

        JLabel hexLabel = new JLabel("HEX");
        hexLabel.setFont(hexLabel.getFont().deriveFont(Font.BOLD));
        hexField = new JTextField(8);
        hexField.setEditable(false);
        hexField.setHorizontalAlignment(JTextField.CENTER);
        hexField.setFont(hexField.getFont().deriveFont(Font.BOLD, 14f));

        codePanel.add(hexLabel);
        codePanel.add(hexField);

        // 현재 색상 미니 스와치
        JPanel swatch = new JPanel();
        swatch.setPreferredSize(new Dimension(28, 28));
        swatch.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));

        south.add(codePanel, BorderLayout.WEST);
        south.add(swatch, BorderLayout.EAST);

        // 스와치도 함께 갱신되도록 previewPanel을 공유해서 업데이트
        // updateColor()에서 previewPanel의 배경색으로 갱신, 여기선 별도 처리 없음
        return south;
    }

    private void setRGB(int r, int g, int b) {
        rSlider.setValue(r);
        gSlider.setValue(g);
        bSlider.setValue(b);
        updateColor();
    }

    private void updateColor() {
        int r = rSlider.getValue();
        int g = gSlider.getValue();
        int b = bSlider.getValue();

        // 숫자 표시 갱신
        rField.setText(Integer.toString(r));
        gField.setText(Integer.toString(g));
        bField.setText(Integer.toString(b));

        // 색상 적용
        Color c = new Color(r, g, b);
        previewPanel.setBackground(c);

        // HEX 코드 표시 (#RRGGBB)
        String hex = String.format("#%02X%02X%02X", r, g, b);
        hexField.setText(hex);

        // 미리보기 텍스트 가독성(밝기)에 따라 밝은/어두운 글자색 자동 조정
        // 간단한 상대휘도 기준
        double luminance = 0.2126 * r + 0.7152 * g + 0.0722 * b; // 0~255
        Color fg = (luminance < 140) ? Color.WHITE : Color.BLACK;
        setPreviewForeground(previewPanel, fg);
        previewPanel.repaint();
    }

    private void setPreviewForeground(Container container, Color fg) {
        for (Component comp : container.getComponents()) {
            comp.setForeground(fg);
            if (comp instanceof Container) {
                setPreviewForeground((Container) comp, fg);
            }
        }
    }

    public static void main(String[] args) {
        // 기본 룩앤필 적용 (선택)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(RGB::new);
    }
}

