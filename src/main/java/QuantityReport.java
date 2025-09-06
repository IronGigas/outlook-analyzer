import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

public class QuantityReport {

	public void quantityReport() {
		
		Ui.mailsText.setText("");
		Ui.convText.setText("");
		
		ArrayList<String> mailFroms = new ArrayList<String>();
		HashSet uniqMailFroms = new HashSet();
		
		for(int i = 0; i < MailsList.mailsList.size(); i++) {
			String from = MailsList.mailsList.get(i).getFrom(); 
			mailFroms.add(from);
			uniqMailFroms.add(from);
		}
				
		Iterator iterator = uniqMailFroms.iterator(); 
		while (iterator.hasNext()){
				String from = iterator.next().toString();
				int occurrences = Collections.frequency(mailFroms, from);
				Ui.mailsText.append(from + ":  " + occurrences + "\n");
		}
		
		ArrayList<String> convFroms = new ArrayList<String>();
		HashSet uniqConvFroms = new HashSet();
		
		for(int i = 0; i < MailsList.conversationList.size(); i++) {
			String from = MailsList.conversationList.get(i).getWhoStarted(); 
			convFroms.add(from);
			uniqConvFroms.add(from);
		}
		
		Iterator iteratorConv = uniqConvFroms.iterator(); 
		while (iteratorConv.hasNext()){
				String from = iteratorConv.next().toString();
				int occurrences = Collections.frequency(convFroms, from);
				Ui.convText.append(from + ":  " + occurrences + "\n");
		}
		
	}
	
}
