import java.awt.CardLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.Properties;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import org.jdatepicker.impl.JDatePanelImpl;
import org.jdatepicker.impl.JDatePickerImpl;
import org.jdatepicker.impl.UtilDateModel;
import javax.swing.ListSelectionModel;
import javax.swing.JCheckBox;

public class Ui {

	public static JFrame frmMailboxAnalyzer;
	public static JPanel contentPane;
	public static JComboBox mailBoxList;
	public static JTable mailsTable;
	public static JTable conversationTable;
	private JPanel mailsPanel;
	public static JPanel reportsPanel;
	private boolean tableFlag = false;
	private JRadioButton rdbtnAgregatedByMail;
	private JRadioButton rdbtnAgregatedByConversation;
	public static JDatePickerImpl datePickerFrom;
	public static JDatePickerImpl datePickerTo;
	private JComboBox reportBoxList;
	private JButton buildReportBtn;
	public static JButton getOutlookDataBtn;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	public static JTextArea mailsText;
	public static JTextArea convText;
	public static JCheckBox concatenateBox;

	public Ui() throws FileNotFoundException, UnsupportedEncodingException{
		frmMailboxAnalyzer = new JFrame();
		frmMailboxAnalyzer.setTitle("Mailbox Analyzer 1.2");
		frmMailboxAnalyzer.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmMailboxAnalyzer.setBounds(100, 100, 1060, 545);
		
		JMenuBar menuBar = new JMenuBar();
		frmMailboxAnalyzer.setJMenuBar(menuBar);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		frmMailboxAnalyzer.setContentPane(contentPane);
		GridBagLayout gbl_contentPane = new GridBagLayout();
		gbl_contentPane.columnWidths = new int[]{154, 148, 196, 219, 155, 166, 62, 0};
		gbl_contentPane.rowHeights = new int[]{36, 44, 0, 0, 0};
		gbl_contentPane.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		gbl_contentPane.rowWeights = new double[]{0.0, 0.0, 1.0, 0.0, Double.MIN_VALUE};
		contentPane.setLayout(gbl_contentPane);
		
		mailBoxList = new JComboBox();
		mailBoxList.setFont(new Font("Tahoma", Font.PLAIN, 11));
		mailBoxGetter bg = new mailBoxGetter();
		bg.getMailBoxes();
		
		lblNewLabel_1 = new JLabel("Choose Mailbox");
		GridBagConstraints gbc_lblNewLabel_1 = new GridBagConstraints();
		gbc_lblNewLabel_1.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_1.gridx = 0;
		gbc_lblNewLabel_1.gridy = 0;
		contentPane.add(lblNewLabel_1, gbc_lblNewLabel_1);
		
		GridBagConstraints gbc_comboBox = new GridBagConstraints();
		gbc_comboBox.gridwidth = 2;
		gbc_comboBox.insets = new Insets(0, 0, 5, 5);
		gbc_comboBox.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBox.gridx = 1;
		gbc_comboBox.gridy = 0;
		contentPane.add(mailBoxList, gbc_comboBox);
		
		concatenateBox = new JCheckBox("Concatenate Mode");
		GridBagConstraints gbc_chckbxNewCheckBox = new GridBagConstraints();
		gbc_chckbxNewCheckBox.anchor = GridBagConstraints.WEST;
		gbc_chckbxNewCheckBox.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxNewCheckBox.gridx = 5;
		gbc_chckbxNewCheckBox.gridy = 0;
		contentPane.add(concatenateBox, gbc_chckbxNewCheckBox);
		
		getOutlookDataBtn = new JButton("Get data from Outlook");
		GridBagConstraints gbc_getOutlookDataBtn = new GridBagConstraints();
		gbc_getOutlookDataBtn.anchor = GridBagConstraints.NORTHWEST;
		gbc_getOutlookDataBtn.insets = new Insets(0, 0, 5, 5);
		gbc_getOutlookDataBtn.gridx = 5;
		gbc_getOutlookDataBtn.gridy = 1;  //0
		contentPane.add(getOutlookDataBtn, gbc_getOutlookDataBtn);
		
		rdbtnAgregatedByMail = new JRadioButton("Aggregated by Mail");
		rdbtnAgregatedByMail.setFont(new Font("Tahoma", Font.PLAIN, 11));
		GridBagConstraints gbc_rdbtnAgregatedByMail = new GridBagConstraints();
		gbc_rdbtnAgregatedByMail.insets = new Insets(0, 0, 5, 5);
		gbc_rdbtnAgregatedByMail.gridx = 0;
		gbc_rdbtnAgregatedByMail.gridy = 1;
		contentPane.add(rdbtnAgregatedByMail, gbc_rdbtnAgregatedByMail);
		
		rdbtnAgregatedByConversation = new JRadioButton("Aggregated by Conversation");
		rdbtnAgregatedByConversation.setFont(new Font("Tahoma", Font.PLAIN, 11));
		GridBagConstraints gbc_rdbtnNewRadioButton = new GridBagConstraints();
		gbc_rdbtnNewRadioButton.gridwidth = 2;
		gbc_rdbtnNewRadioButton.anchor = GridBagConstraints.WEST;
		gbc_rdbtnNewRadioButton.insets = new Insets(0, 0, 5, 5);
		gbc_rdbtnNewRadioButton.gridx = 1;
		gbc_rdbtnNewRadioButton.gridy = 1;
		contentPane.add(rdbtnAgregatedByConversation, gbc_rdbtnNewRadioButton);
		
		UtilDateModel modelFrom = new UtilDateModel();
		modelFrom.setYear(modelFrom.getYear()-1);
		modelFrom.setSelected(true);
		Properties propFrom = new Properties();
		propFrom.put("text.FromDay", "FromDay");
		propFrom.put("text.FromMonth", "FromMonth");
		propFrom.put("text.FromYear", "FromYear");
		JDatePanelImpl datePanelFrom = new JDatePanelImpl(modelFrom, propFrom);
		datePickerFrom = new JDatePickerImpl(datePanelFrom, new DateLabelFormatter());
		GridBagConstraints gbc_datePickerFrom = new GridBagConstraints();
		gbc_datePickerFrom.insets = new Insets(0, 0, 5, 5);
		gbc_datePickerFrom.fill = GridBagConstraints.BOTH;
		gbc_datePickerFrom.gridx = 4;
		gbc_datePickerFrom.gridy = 0; 
		contentPane.add(datePickerFrom, gbc_datePickerFrom);	
		
		UtilDateModel modelTo = new UtilDateModel();
		modelTo.setSelected(true);
		Properties propTo = new Properties();
		propTo.put("text.today", "Today");
		propTo.put("text.month", "Month");
		propTo.put("text.year", "Year");
		JDatePanelImpl datePanelTo = new JDatePanelImpl(modelTo, propTo);
		datePickerTo = new JDatePickerImpl(datePanelTo, new DateLabelFormatter());
		GridBagConstraints gbc_datePickerTo = new GridBagConstraints();
		gbc_datePickerTo.insets = new Insets(0, 0, 5, 5);
		gbc_datePickerTo.fill = GridBagConstraints.BOTH;
		gbc_datePickerTo.gridx = 4;
		gbc_datePickerTo.gridy = 1; 
		contentPane.add(datePickerTo, gbc_datePickerTo);

		JLabel dateToLabel = new JLabel("Date To...");
		GridBagConstraints gbc_dateToLabel = new GridBagConstraints();
		gbc_dateToLabel.anchor = GridBagConstraints.EAST;
		gbc_dateToLabel.insets = new Insets(0, 0, 5, 5);
		gbc_dateToLabel.gridx = 3;
		gbc_dateToLabel.gridy = 1;
		contentPane.add(dateToLabel, gbc_dateToLabel);
		
		JLabel dateFromLabel = new JLabel("Date From...");
		GridBagConstraints gbc_dateFromLabel = new GridBagConstraints();
		gbc_dateFromLabel.anchor = GridBagConstraints.EAST;
		gbc_dateFromLabel.insets = new Insets(0, 0, 5, 5);
		gbc_dateFromLabel.gridx = 3;
		gbc_dateFromLabel.gridy = 0;
		contentPane.add(dateFromLabel, gbc_dateFromLabel);
		
		JSplitPane splitPane = new JSplitPane();
		splitPane.setOrientation(JSplitPane.VERTICAL_SPLIT);
		GridBagConstraints gbc_splitPane = new GridBagConstraints();
		gbc_splitPane.gridwidth = 7;
		gbc_splitPane.insets = new Insets(0, 0, 5, 0);
		gbc_splitPane.fill = GridBagConstraints.BOTH;
		gbc_splitPane.gridx = 0;
		gbc_splitPane.gridy = 2;
		splitPane.setDividerLocation(205);
		contentPane.add(splitPane, gbc_splitPane);
		
		mailsPanel = new JPanel();
		splitPane.setLeftComponent(mailsPanel);
		mailsPanel.setLayout(new CardLayout(0, 0));
		
		reportsPanel = new JPanel();
		splitPane.setRightComponent(reportsPanel);
		reportsPanel.setLayout(new CardLayout(0, 0));
		
		rdbtnAgregatedByMail.setSelected(true);
		
		mailsTable = new JTable();
		mailsTable.setFillsViewportHeight(true);
		mailsTable.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		mailsTable.setCellSelectionEnabled(true);
		mailsTable.setAutoCreateRowSorter(true);
		mailsTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		mailsTable.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null, null, null, null, null, null, null},
			},
			new String[] {
				"From", "Coutry", "Subject", "Received", "Categories", "Size", "Attachment", "To", "Cc", "Read"
			}
		));
		mailsTable.getColumnModel().getColumn(0).setPreferredWidth(141);
		mailsTable.getColumnModel().getColumn(1).setPreferredWidth(45);
		mailsTable.getColumnModel().getColumn(2).setPreferredWidth(240);
		mailsTable.getColumnModel().getColumn(3).setPreferredWidth(95);
		mailsTable.getColumnModel().getColumn(4).setPreferredWidth(112);
		mailsTable.getColumnModel().getColumn(5).setPreferredWidth(44);
		mailsTable.getColumnModel().getColumn(6).setPreferredWidth(71);
		mailsTable.getColumnModel().getColumn(7).setPreferredWidth(115);
		mailsTable.getColumnModel().getColumn(8).setPreferredWidth(120);
		mailsTable.getColumnModel().getColumn(9).setPreferredWidth(60);
				
		mailsText = new JTextArea();
		
		JScrollPane mailsTextScrollPane = new JScrollPane(mailsText);
		mailsTextScrollPane.setViewportView(mailsText);
		reportsPanel.add(mailsTextScrollPane, "agregatedByMail");
		
		JScrollPane mailTableScrollPane = new JScrollPane(mailsTable);
		mailTableScrollPane.setViewportView(mailsTable);
		mailsPanel.add(mailTableScrollPane, "agregatedByMail");
	
		conversationTable = new JTable();
		conversationTable.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		conversationTable.setCellSelectionEnabled(true);
		conversationTable.setAutoCreateRowSorter(true);
		conversationTable.setFillsViewportHeight(true);
		conversationTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		conversationTable.setModel(new DefaultTableModel(
				new Object[][] {
					{null, null, null, null, null, null, null, null, null},
				},
				new String[] {
					"Who Started", "Coutry", "Subject", "Mails Count", "Starting Date", "Ending Date", "Most with Category", "Categories", "Read"
				}
			));
		conversationTable.getColumnModel().getColumn(0).setPreferredWidth(141);
		conversationTable.getColumnModel().getColumn(1).setPreferredWidth(45);
		conversationTable.getColumnModel().getColumn(2).setPreferredWidth(237);
		conversationTable.getColumnModel().getColumn(3).setPreferredWidth(80);
		conversationTable.getColumnModel().getColumn(4).setPreferredWidth(120);
		conversationTable.getColumnModel().getColumn(5).setPreferredWidth(120);
		conversationTable.getColumnModel().getColumn(6).setPreferredWidth(120);
		conversationTable.getColumnModel().getColumn(7).setPreferredWidth(120);
		conversationTable.getColumnModel().getColumn(8).setPreferredWidth(60);
		
		JScrollPane convTableScrollPane = new JScrollPane(conversationTable);
		convTableScrollPane.setViewportView(conversationTable);
		
		mailsPanel.add(convTableScrollPane, "agregatedByConversation");
		
		convText = new JTextArea();
		
		JScrollPane reportsTextScrollPane = new JScrollPane(convText);
		reportsTextScrollPane.setViewportView(convText);
		reportsPanel.add(reportsTextScrollPane, "agregatedByConversation");
		
		lblNewLabel = new JLabel("Choose report");
		GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
		gbc_lblNewLabel.insets = new Insets(0, 0, 0, 5);
		gbc_lblNewLabel.gridx = 0;
		gbc_lblNewLabel.gridy = 3;
		contentPane.add(lblNewLabel, gbc_lblNewLabel);
		
		reportBoxList = new JComboBox();
		GridBagConstraints gbc_reportBox = new GridBagConstraints();
		gbc_reportBox.gridwidth = 2;
		gbc_reportBox.insets = new Insets(0, 0, 0, 5);
		gbc_reportBox.fill = GridBagConstraints.HORIZONTAL;
		gbc_reportBox.gridx = 1;
		gbc_reportBox.gridy = 3;
		contentPane.add(reportBoxList, gbc_reportBox);
		
		reportBoxList.addItem("Country Report");
		reportBoxList.addItem("Category Report (unseparated)");
		reportBoxList.addItem("Category Report (separated)");
		reportBoxList.addItem("Quantity Report");
		reportBoxList.addItem("Frequency Report");
		
		
		buildReportBtn = new JButton("Generate Report");
		GridBagConstraints gbc_buildReportBtn = new GridBagConstraints();
		gbc_buildReportBtn.ipadx = 30;
		gbc_buildReportBtn.anchor = GridBagConstraints.WEST;
		gbc_buildReportBtn.insets = new Insets(0, 0, 0, 5);
		gbc_buildReportBtn.gridx = 5;
		gbc_buildReportBtn.gridy = 3;
		contentPane.add(buildReportBtn, gbc_buildReportBtn);
		
		JMenu aboutMenu = new JMenu("About");
		JMenu fileMenu = new JMenu("File");
		JMenuItem exit = new JMenuItem("Exit");
		menuBar.add(fileMenu);
		menuBar.add(aboutMenu);
		fileMenu.add(exit);
		exit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, ActionEvent.CTRL_MASK));
		
		///listeners///////////////////////////////////////////////
		
		getOutlookDataBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(concatenateBox.isSelected() == false){
				MailsList.mailsList.clear();}
				
				MailsList.conversationList.clear();
				
				DefaultTableModel mailsModel = (DefaultTableModel) mailsTable.getModel();
				int rowCount = mailsModel.getRowCount();
				for (int i = rowCount - 1; i >= 0; i--) {
					mailsModel.removeRow(i);
				}
				if(mailsModel.getRowCount() == 0){mailsModel.addRow(new Object[]{null,null,null,null,null,null,null,null,null});}
				
				DefaultTableModel convModel = (DefaultTableModel) conversationTable.getModel();
				int rowCount2 = convModel.getRowCount();
				for (int i = rowCount2 - 1; i >= 0; i--) {
					convModel.removeRow(i);
				}
				if(convModel.getRowCount() == 0){convModel.addRow(new Object[]{null,null,null,null,null,null,null,null,null});}

				Ui.mailsText.setText("");
				Ui.convText.setText("");

				try{
					mailGetter mg = new mailGetter();
					try {
						mg.getMails();
					} catch (FileNotFoundException e1) {
						e1.printStackTrace();
					} catch (UnsupportedEncodingException e1) {
						e1.printStackTrace();
					}
				}
				catch (Exception ex)
				{
					StringWriter sw = new StringWriter();
					PrintWriter pw = new PrintWriter(sw);
					ex.printStackTrace(pw);
					Ui.mailsText.setText(sw.toString());
				}
				
			}	
		});
		
		buildReportBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				String reportKind = reportBoxList.getSelectedItem().toString();
				
				if(reportKind.equals("Country Report")){Reports r = new Reports(); r.countryReport();}
				else if(reportKind.equals("Category Report (unseparated)")){Reports r = new Reports(); r.categoryReportUn();}
				else if(reportKind.equals("Category Report (separated)")){Reports r = new Reports(); r.categoryReportSe();}
				else if(reportKind.equals("Quantity Report")){Reports r = new Reports(); r.quantityReport();}
				else if(reportKind.equals("Frequency Report")){Reports r = new Reports(); r.frequencyReport();}

			}
		});
		
		rdbtnAgregatedByMail.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(rdbtnAgregatedByConversation.isSelected()){
					rdbtnAgregatedByMail.setSelected(true);
					rdbtnAgregatedByConversation.setSelected(false);
					tableSwitch();
				}

			}
		});
		
		rdbtnAgregatedByConversation.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(rdbtnAgregatedByMail.isSelected()){
					rdbtnAgregatedByMail.setSelected(false);
					rdbtnAgregatedByConversation.setSelected(true);
					tableSwitch();
				}

			}
		});
		
		exit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		
	}
	
	public void tableSwitch() {
		
	    CardLayout cl = (CardLayout)(mailsPanel.getLayout());
	    CardLayout rcl = (CardLayout)(reportsPanel.getLayout());
	    
	    if(tableFlag == false){
	    cl.show(mailsPanel, "agregatedByConversation");
	    rcl.show(reportsPanel, "agregatedByConversation");
	    tableFlag = true;}
	    
	    else if(tableFlag == true){
		cl.show(mailsPanel, "agregatedByMail");
		rcl.show(reportsPanel, "agregatedByMail");
		tableFlag = false;}
	}
	
}
