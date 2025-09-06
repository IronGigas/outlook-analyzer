import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import com.moyosoft.connector.com.ComponentObjectModelException;
import com.moyosoft.connector.exception.LibraryNotFoundException;
import com.moyosoft.connector.ms.outlook.Outlook;
import com.moyosoft.connector.ms.outlook.folder.OutlookFolder;
import com.moyosoft.connector.ms.outlook.item.ItemsCollection;
import com.moyosoft.connector.ms.outlook.item.OutlookItem;
import com.moyosoft.connector.ms.outlook.mail.OutlookMail;

public class mailGetter implements Runnable {
	
	public static Outlook outlookApplication;
	public static OutlookFolder folder;
	public static ItemsCollection mails;
	public static int mailId;
	public static int ticker;
	public static int folderSize;
	
	private int yearFrom;
	private int monthFrom;
	private int dayFrom;
	private int yearTo;
	private int monthTo;
	private int dayTo;
	
	public void getMails() throws FileNotFoundException, UnsupportedEncodingException {

		yearFrom = Ui.datePickerFrom.getModel().getYear();
		monthFrom = Ui.datePickerFrom.getModel().getMonth();
		dayFrom = Ui.datePickerFrom.getModel().getDay();
		
		yearTo = Ui.datePickerTo.getModel().getYear();
		monthTo = Ui.datePickerTo.getModel().getMonth();
		dayTo = Ui.datePickerTo.getModel().getDay();

		new Thread(){
		    public void run(){
		    	
		    	Ui.getOutlookDataBtn.setEnabled(false);
		    	ticker = 0;
		    	mailId = 1;
		    	folderSize = 0;
		
		    try{
			
		    	Ui.mailsText.setText("initialization...");
			
		    	outlookApplication = new Outlook();
		    	folder = outlookApplication.getFolder(Ui.mailBoxList.getSelectedItem().toString());     
		    	mails = folder.getItems();
		    	folderSize = mails.size();
		    	checkFirstMailDateAndGo();

		    	if(folderSize == 0){Ui.mailsText.setText("Seems folder is empty");}
		    
		    	outlookApplication.dispose();
		    	fullfilTables();
		    	Sound sd = new Sound();
		    	sd.play();
		    	Ui.mailsText.setText("mails loaded: " +  (mailId-1));
		    	}

		
		    catch (ComponentObjectModelException ex)
		    {
		    	System.out.println("COM error has occured: ");
		    	StringWriter sw = new StringWriter();
		    	PrintWriter pw = new PrintWriter(sw);
		    	ex.printStackTrace(pw);
		    	Ui.mailsText.setText(sw.toString());
		    }
		    catch (LibraryNotFoundException ex)
		    {
		    	System.out.println("The Java Outlook Library hasn't been found.");
		    	StringWriter sw = new StringWriter();
		    	PrintWriter pw = new PrintWriter(sw);
		    	ex.printStackTrace(pw);
		    	Ui.mailsText.setText(sw.toString());
		    }
		    catch (Exception e)
		    {
		    	StringWriter sw = new StringWriter();
		    	PrintWriter pw = new PrintWriter(sw);
		    	e.printStackTrace(pw);
		    	Ui.mailsText.setText(sw.toString());
		    }
		
		    Ui.getOutlookDataBtn.setEnabled(true);
		    }
		}.start();
	}
			
	public boolean isItWithin(Date mailDate) {
		boolean decision = true;
		
		int mailYear = mailDate.getYear() + 1900;
		int mailMonth = mailDate.getMonth();
		int mailDay = mailDate.getDate();

		Date mailDates = new Date();
		mailDates.setYear(mailYear);
		mailDates.setMonth(mailMonth);
		mailDates.setDate(mailDay);
		
		Date fromDates = new Date();
		fromDates.setYear(yearFrom);
		fromDates.setMonth(monthFrom);
		fromDates.setDate(dayFrom);
		
		Date toDates = new Date();
		toDates.setYear(yearTo);
		toDates.setMonth(monthTo);
		toDates.setDate(dayTo);
		
		if(mailDates.getTime() <= toDates.getTime() && mailDates.getTime() >= fromDates.getTime())
			{decision = true;}
		else {decision = false; mailMonth = mailMonth+1; Ui.mailsText.setText("Currently checking mails from " + mailDay + "-" + mailMonth + "-" + mailYear + "...");}
		
		return decision;
	}
	
	public boolean outOfRange(Date mailDate) {
		boolean decision = false;
		
		int mailYear = mailDate.getYear() + 1900;
		int mailMonth = mailDate.getMonth();
		int mailDay = mailDate.getDate() +1;
		
		Date mailDates = new Date();
		mailDates.setYear(mailYear);
		mailDates.setMonth(mailMonth);
		mailDates.setDate(mailDay);
		
		Date fromDates = new Date();
		fromDates.setYear(yearFrom);
		fromDates.setMonth(monthFrom);
		fromDates.setDate(dayFrom);
		
		if(mailDates.getTime()+10 < fromDates.getTime())
			decision = true;
		else decision = false;
		
		return decision;
	}
	
	public void fullfilTables() {
		
		DefaultTableModel mailsModel = (DefaultTableModel) Ui.mailsTable.getModel();
		mailsModel.removeRow(0);
		
		DefaultTableModel convModel = (DefaultTableModel) Ui.conversationTable.getModel();
		convModel.removeRow(0);
	
		for(int i = 0; i < MailsList.mailsList.size(); i++) {
			mailsModel.addRow(new Object[]{
				MailsList.mailsList.get(i).getFrom(),
				MailsList.mailsList.get(i).getCoutry(),
				MailsList.mailsList.get(i).getSubject(),
				MailsList.mailsList.get(i).getReceivedTime().toString(),
				MailsList.mailsList.get(i).getCategories(),
				MailsList.mailsList.get(i).getSize() + " KB",
				MailsList.mailsList.get(i).getAttach(),
				MailsList.mailsList.get(i).getTo(),
				MailsList.mailsList.get(i).getCc(),
				MailsList.mailsList.get(i).getReaded()
			});
		}
	
		BuildConversations bc = new BuildConversations();
		bc.buildConversations();

		for(int i = 0; i < MailsList.conversationList.size(); i++) {
			convModel.addRow(new Object[]{
				MailsList.conversationList.get(i).getWhoStarted(),
				MailsList.conversationList.get(i).getCoutry(),
				MailsList.conversationList.get(i).getSubject(),
				MailsList.conversationList.get(i).getConversationQty(),
				MailsList.conversationList.get(i).getFirstMailTime(),
				MailsList.conversationList.get(i).getLastMailTime(),
				MailsList.conversationList.get(i).getMostCategory(),
				MailsList.conversationList.get(i).getCategories(),
				MailsList.conversationList.get(i).getReaded()
			});
		}
	}
	
	public void checkConnect(int tick) {
		if(tick > 25){
			outlookApplication.dispose();
			try {
				outlookApplication = new Outlook();
			} catch (ComponentObjectModelException e) {
				e.printStackTrace();
			} catch (LibraryNotFoundException e) {
				e.printStackTrace();
			}
			folder = outlookApplication.getFolder(Ui.mailBoxList.getSelectedItem().toString());
			mails = folder.getItems();
			ticker = 0;
		}
	}
	
	public void backwardCicle() {
		mainloop:
		for (int x = folderSize-1; x > 0; x--) {
			checkConnect(ticker);
			OutlookItem item = mails.get(x);
			ticker++;
		        
		    if(item != null && item.getType().isMail()){
		       OutlookMail mail = (OutlookMail) item;
		       Date ReceivedTime = mail.getReceivedTime();
		           
		       if(outOfRange(ReceivedTime) == true){System.out.println("breaket"); break mainloop;}
		       if(isItWithin(ReceivedTime) == true){
		    	   String from = mail.getFrom();
		    	   if(from.substring(0, 3).equals("/O=")){from = mail.getSentOnBehalfOfName();}
		    	   String coutry = from.substring(from.lastIndexOf(".") + 1);
		    	   if(from.indexOf('.') == (-1)){coutry = mailBoxGetter.defaultDomain;}
		    	   new MyMail(mailId, 
		        			  mail.getConversationIndex(), 
		        			  mail.getConversationTopic(), 
		        			  from,
		        			  coutry,
		        			  mail.getSubject(), 
		        			  ReceivedTime,
		        			  mail.getCategories(), 
		        			  mail.getSize(), 
		        			  mail.getAttachmentsCount(), 
		        			  mail.getTo(), 
		        			  mail.getCC(), 
		        			  mail.isUnRead());
		        	   mailId++;
		        	   

		        	   SwingUtilities.invokeLater(new Runnable(){
		        		   public void run(){
		        			   Ui.mailsText.setText("mails loaded: " +  (mailId-1));
		        		       }
		        		   }); 
		        		  	try{
		        			   Thread.sleep(1);
		        		   }catch(Exception e){}
		       };
		    }
		}
	}
	
	public void straightCicle() {
		mainloop:
		for (int x = 0; x < folderSize; x++) {
			checkConnect(ticker);
			OutlookItem item = mails.get(x);
			ticker++;
		        
		    if(item != null && item.getType().isMail()){
		       OutlookMail mail = (OutlookMail) item;
		       Date ReceivedTime = mail.getReceivedTime();
		           
		       if(outOfRange(ReceivedTime) == true){System.out.println("breaket"); break mainloop;}
		       if(isItWithin(ReceivedTime) == true){
		    	   String from = mail.getFrom();
		    	   if(from.substring(0, 3).equals("/O=")){from = mail.getSentOnBehalfOfName();}
		    	   String coutry = from.substring(from.lastIndexOf(".") + 1);
		    	   if(from.indexOf('.') == (-1)){coutry = mailBoxGetter.defaultDomain;}
		    	   new MyMail(mailId, 
		        			  mail.getConversationIndex(), 
		        			  mail.getConversationTopic(), 
		        			  from,
		        			  coutry,
		        			  mail.getSubject(), 
		        			  ReceivedTime,
		        			  mail.getCategories(), 
		        			  mail.getSize(), 
		        			  mail.getAttachmentsCount(), 
		        			  mail.getTo(), 
		        			  mail.getCC(), 
		        			  mail.isUnRead());
		        	   mailId++;
		        	   

		        	   SwingUtilities.invokeLater(new Runnable(){
		        		   public void run(){
		        			   Ui.mailsText.setText("mails loaded: " +  (mailId-1));
		        		       }
		        		   }); 
		        		  	try{
		        			   Thread.sleep(1);
		        		   }catch(Exception e){}
		       };
		    }
		}
	}
	
	public void checkFirstMailDateAndGo() {
		Date firstMailDate = new Date();
		Date mailDate = new Date();
		
		mainloop:
		for (int x = 0; x < folderSize; x++) {
			checkConnect(ticker);
			OutlookItem item = mails.get(x);
			ticker++;
		        
		    if(item != null && item.getType().isMail()){
		       OutlookMail mail = (OutlookMail) item;
		       firstMailDate = mail.getReceivedTime();
		       
		       int mailYear = firstMailDate.getYear() + 1900;
		       int mailMonth = firstMailDate.getMonth();
		       int mailDay = firstMailDate.getDate();
				
		       mailDate = new Date();
		       mailDate.setYear(mailYear);
		       mailDate.setMonth(mailMonth);
		       mailDate.setDate(mailDay);
		       
		       break mainloop;
		    }
		}
		
		Date toDate = new Date();
		toDate.setYear(yearTo);
		toDate.setMonth(monthTo);
		toDate.setDate(dayTo);
		
		Date fromDate = new Date();
		fromDate.setYear(yearFrom);
		fromDate.setMonth(monthFrom);
		fromDate.setDate(dayFrom);
		
		if(mailDate.getTime() <= toDate.getTime() && mailDate.getTime() >= fromDate.getTime()){
			straightCicle();  //начинаем с верхних писем
		}
		else if(mailDate.getTime() < toDate.getTime()){ 
			backwardCicle();  //начинаем с нижних писем
		}
		else if(mailDate.getTime() > toDate.getTime() && mailDate.getTime() > fromDate.getTime()){ 
			straightCicle();  //начинаем с верхних писем
		}
		else straightCicle();

	}
	
	@Override
	public void run() {
	}
}
