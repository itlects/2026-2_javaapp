package exam;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class MemberManagerExam extends JFrame {
    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtPhone;
    private JComboBox<String> cbGrade;
    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;
    private JTable table;
    private DefaultTableModel model;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                MemberManagerExam frame = new MemberManagerExam();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public MemberManagerExam() {
        // ===== 5.1 JFrame 설정 (WindowBuilder Properties) =====
        setTitle("회원 데이터 관리");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 650, 480);
        setResizable(true);

        // ===== 5.2 레이아웃 (WindowBuilder Design 탭에서 생성되는 코드) =====
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(12, 12, 12, 12));
        contentPane.setLayout(new BorderLayout(8, 8));
        setContentPane(contentPane);

        JPanel panelNorth = new JPanel();
        panelNorth.setLayout(new BorderLayout(8, 8));
        contentPane.add(panelNorth, BorderLayout.NORTH);

        // ===== 5.3 입력 컴포넌트 =====
        JPanel titledPanelInput = new JPanel();
        titledPanelInput.setBorder(new TitledBorder("회원 정보 입력"));
        titledPanelInput.setLayout(new GridLayout(2, 4, 8, 8));
        panelNorth.add(titledPanelInput, BorderLayout.CENTER);

        titledPanelInput.add(new JLabel("회원번호"));
        txtId = new JTextField();
        titledPanelInput.add(txtId);

        titledPanelInput.add(new JLabel("이름"));
        txtName = new JTextField();
        titledPanelInput.add(txtName);

        titledPanelInput.add(new JLabel("등급"));
        cbGrade = new JComboBox<>();
        cbGrade.setModel(new DefaultComboBoxModel<>(new String[] {"일반", "VIP", "VVIP"}));
        titledPanelInput.add(cbGrade);

        titledPanelInput.add(new JLabel("연락처"));
        txtPhone = new JTextField();
        titledPanelInput.add(txtPhone);

        // 버튼 4개: 입력 폼 오른쪽(EAST)에 세로 한 열
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 1, 6, 6));
        panelNorth.add(buttonPanel, BorderLayout.EAST);

        btnAdd = new JButton("등록");
        buttonPanel.add(btnAdd);
        btnUpdate = new JButton("수정");
        buttonPanel.add(btnUpdate);
        btnDelete = new JButton("삭제");
        buttonPanel.add(btnDelete);
        btnClear = new JButton("초기화");
        buttonPanel.add(btnClear);

        // ===== 회원 목록 영역 =====
        JPanel panelCenter = new JPanel();
        panelCenter.setLayout(new BorderLayout(0, 0));
        contentPane.add(panelCenter, BorderLayout.CENTER);

        JPanel titledPanelList = new JPanel();
        titledPanelList.setBorder(new TitledBorder("회원 목록"));
        titledPanelList.setLayout(new BorderLayout(0, 0));
        panelCenter.add(titledPanelList, BorderLayout.CENTER);

        JScrollPane scrollPane = new JScrollPane();
        titledPanelList.add(scrollPane, BorderLayout.CENTER);

        table = new JTable();
        scrollPane.setViewportView(table);

        // ===== WindowBuilder 코드 끝 → 직접 작성한 데이터·이벤트 처리 =====
        initializeTable();
        loadInitialData();
        bindEvents();
        setLocationRelativeTo(null);
    }

    // 5.4 TODO 1~2
    private void initializeTable() {
        String[] columns = {"회원번호", "이름", "등급", "연락처"};
        model = new DefaultTableModel(columns, 0) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table.setModel(model);                                          // TODO 1
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);    // TODO 2
    }

    // 5.5 TODO 3
    private void loadInitialData() {
        model.addRow(new Object[]{"M001", "홍길동", "일반", "010-1111-1111"});
        model.addRow(new Object[]{"M002", "김영희", "VIP", "010-2222-2222"});   // TODO 3
    }

    // 5.6~5.10 이벤트 연결
    private void bindEvents() {
        btnAdd.addActionListener(e -> addMember());
        btnUpdate.addActionListener(e -> updateMember());
        btnDelete.addActionListener(e -> deleteMember());
        btnClear.addActionListener(e -> clearForm());
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showSelectedMember();
            }
        });
    }

    // 5.6 TODO 4~6
    private void addMember() {
        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String grade = (String) cbGrade.getSelectedItem();
        String phone = txtPhone.getText().trim();

        if (id.isEmpty() || name.isEmpty()) {                            // TODO 4
            JOptionPane.showMessageDialog(this, "회원번호와 이름을 입력하세요.");
            return;
        }
        for (int i = 0; i < model.getRowCount(); i++) {                  // TODO 5
            if (id.equals(model.getValueAt(i, 0).toString())) {
                JOptionPane.showMessageDialog(this, "이미 등록된 회원번호입니다.");
                return;
            }
        }
        model.addRow(new Object[]{id, name, grade, phone});              // TODO 6
        clearForm();
    }

    // 5.7 TODO 7~8
    private void showSelectedMember() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        txtId.setText(model.getValueAt(row, 0).toString());
        txtName.setText(model.getValueAt(row, 1).toString());
        cbGrade.setSelectedItem(model.getValueAt(row, 2).toString());
        txtPhone.setText(model.getValueAt(row, 3).toString());
    }

    // 5.8 TODO 9
    private void updateMember() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "수정할 회원을 선택하세요.");
            return;
        }
        model.setValueAt(txtId.getText().trim(), row, 0);
        model.setValueAt(txtName.getText().trim(), row, 1);
        model.setValueAt(cbGrade.getSelectedItem(), row, 2);
        model.setValueAt(txtPhone.getText().trim(), row, 3);
    }

    // 5.9 TODO 10~11
    private void deleteMember() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "삭제할 회원을 선택하세요.");
            return;
        }
        int answer = JOptionPane.showConfirmDialog(
            this, "선택한 회원을 삭제할까요?", "삭제 확인", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            model.removeRow(row);
            clearForm();
        }
    }

    // 5.10 TODO 12~14
    private void clearForm() {
        table.clearSelection();          // TODO 14 (먼저 해제해야 선택 이벤트가 입력칸을 다시 채우지 않음)
        txtId.setText("");               // TODO 12
        txtName.setText("");
        txtPhone.setText("");
        cbGrade.setSelectedItem("일반");  // TODO 13
    }
}
