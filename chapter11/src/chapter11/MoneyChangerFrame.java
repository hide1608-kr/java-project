package chapter11;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MoneyChangerFrame extends JFrame {
    public MoneyChangerFrame() {
        setTitle("Money change");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(new MyPanel());

        setSize(300, 300);
        setVisible(true);
    }

    class MyPanel extends JPanel {
        private int[] unit = {50000, 10000, 1000, 500, 100, 50, 10, 1};
        private String[] text = {"오만원", "만원", "천원", "500원", 
                                 "100원", "50원", "10원", "1원"};
        private JTextField source;
        private JTextField[] tf = new JTextField[8];
        private JCheckBox[] cb = new JCheckBox[8];

        public MyPanel() {
            setBackground(Color.YELLOW);
            setLayout(null);

            JLabel la = new JLabel("금액");
            la.setHorizontalAlignment(JLabel.RIGHT);
            la.setSize(50, 20);
            la.setLocation(20, 20);
            add(la);

            source = new JTextField(30);
            source.setSize(100, 20);
            source.setLocation(100, 20);
            add(source);

            JButton calBtn = new JButton("계산");
            calBtn.setSize(70, 20);
            calBtn.setLocation(210, 20);
            add(calBtn);

            JLabel unitLabel = new JLabel("화폐 단위");
            unitLabel.setHorizontalAlignment(JLabel.CENTER);
            unitLabel.setSize(70, 20);
            unitLabel.setLocation(30, 45);
            add(unitLabel);

            JLabel countLabel = new JLabel("교환 개수");
            countLabel.setHorizontalAlignment(JLabel.CENTER);
            countLabel.setSize(70, 20);
            countLabel.setLocation(120, 45);
            add(countLabel);

            JLabel selectLabel = new JLabel("사용 여부");
            selectLabel.setHorizontalAlignment(JLabel.CENTER);
            selectLabel.setSize(70, 20);
            selectLabel.setLocation(190, 45);
            add(selectLabel);

            for (int i = 0; i < text.length; i++) {
                la = new JLabel(text[i]);
                la.setHorizontalAlignment(JLabel.RIGHT);
                la.setSize(50, 20);
                la.setLocation(50, 70 + i * 20);
                add(la);

                tf[i] = new JTextField(30);
                tf[i].setHorizontalAlignment(JTextField.CENTER);
                tf[i].setSize(70, 20);
                tf[i].setLocation(120, 70 + i * 20);
                add(tf[i]);

                cb[i] = new JCheckBox();
                cb[i].setSelected(true);
                cb[i].setSize(20, 20);
                cb[i].setLocation(215, 70 + i * 20);
                cb[i].setOpaque(false);
                add(cb[i]);
            }

            JLabel remain_money = new JLabel("교환되지 못한 금액: 0원");
            remain_money.setHorizontalAlignment(JLabel.CENTER);
            remain_money.setSize(260, 20);
            remain_money.setLocation(10, 240);
            add(remain_money);

            calBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String str = source.getText();

                    if (str.length() == 0) {
                        return;
                    }

                    int money = Integer.parseInt(str);
                    int res;
                    for (int i = 0; i < unit.length; i++) {
                        if (!cb[i].isSelected()) {
                            tf[i].setText("0");
                            continue;
                        }

                        res = money / unit[i];
                        tf[i].setText(Integer.toString(res));

                        if (res > 0) {
                            money = money % unit[i];
                        }
                    }

                    remain_money.setText("교환되지 못한 금액: " + money + "원");
                }
            });
        }
    }

    public static void main(String[] args) {
        new MoneyChangerFrame();
    }
}
