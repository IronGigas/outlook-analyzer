import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

public class CountryReport {

	public void countryReport() {
		
		Ui.mailsText.setText("");
		Ui.convText.setText("");
		
		ArrayList<String> mailCountries = new ArrayList<String>();
		HashSet uniqMailCountries = new HashSet();
		
		for(int i = 0; i < MailsList.mailsList.size(); i++) {
			String from = MailsList.mailsList.get(i).getFrom(); 
			String country = from.substring(from.lastIndexOf(".") + 1);
			if(from.indexOf('.') == (-1)){country = mailBoxGetter.defaultDomain;}
			mailCountries.add(country);
			uniqMailCountries.add(country);
		}
				
		Iterator iterator = uniqMailCountries.iterator(); 
		while (iterator.hasNext()){
				String country = iterator.next().toString();
				int occurrences = Collections.frequency(mailCountries, country);
				Ui.mailsText.append(country + ":  " + occurrences + "\n");
		}
		
		
		ArrayList<String> convCountries = new ArrayList<String>();
		HashSet uniqConvCountries = new HashSet();
		
		for(int i = 0; i < MailsList.conversationList.size(); i++) {
			String from = MailsList.conversationList.get(i).getWhoStarted(); 
			String country = from.substring(from.lastIndexOf(".") + 1);
			if(from.indexOf('.') == (-1)){country = mailBoxGetter.defaultDomain;}
			convCountries.add(country);
			uniqConvCountries.add(country);
		}
		
		Iterator iteratorConv = uniqConvCountries.iterator(); 
		while (iteratorConv.hasNext()){
				String country = iteratorConv.next().toString();
				int occurrences = Collections.frequency(convCountries, country);
				//System.out.println(country + "  " + occurrences);
				Ui.convText.append(country + ":  " + occurrences + "\n");
		}
		
	}
	
}
