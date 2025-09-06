import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class FrequencyReport {

	private SimpleDateFormat formatter;
	
	public void frequencyReportClear() {
		Ui.mailsText.setText("");
		Ui.convText.setText("");
	}
	
	public void frequencyReportDays() {

		Ui.mailsText.append("=================" + "\n");
		Ui.mailsText.append("PER DAY" + "\n");
		
		ArrayList<String> dates = new ArrayList<String>();
		HashSet uniqDates = new HashSet();
		
		for(int i = 0; i < MailsList.mailsList.size(); i++) {
			Date dateRec = MailsList.mailsList.get(i).getReceivedTime(); 
			formatter = new SimpleDateFormat("yyyyMMdd");
			String date = formatter.format(dateRec);
			dates.add(date);
			uniqDates.add(date);
		}
		
		List sortedListMail = new ArrayList(uniqDates);
		Collections.sort(sortedListMail, Collections.reverseOrder());
		Iterator iterator = sortedListMail.iterator(); 
		while (iterator.hasNext()){
				String dat = iterator.next().toString();
				int occurrences = Collections.frequency(dates, dat);
				Ui.mailsText.append(dat.substring(6) + "-" + dat.substring(4,6) + "-" + dat.substring(0,4) +  ":  " + occurrences + "\n");
		}
		
		Ui.convText.append("=================" + "\n");
		Ui.convText.append("PER DAY" + "\n");
		
		ArrayList<String> convDates = new ArrayList<String>();
		HashSet uniqConvDates = new HashSet();
		
		for(int i = 0; i < MailsList.conversationList.size(); i++) {
			Date dateRec = MailsList.conversationList.get(i).getFirstMailTime();
			formatter = new SimpleDateFormat("yyyyMMdd");
			String date = formatter.format(dateRec);
			convDates.add(date);
			uniqConvDates.add(date);
		}
		
		List sortedListConv = new ArrayList(uniqConvDates);
		Collections.sort(sortedListConv, Collections.reverseOrder());
		Iterator iteratorConv = sortedListConv.iterator(); 
		while (iteratorConv.hasNext()){
				String dat = iteratorConv.next().toString();
				int occurrences = Collections.frequency(convDates, dat);
				Ui.convText.append(dat.substring(6) + "-" + dat.substring(4,6) + "-" + dat.substring(0,4) +  ":  " + occurrences + "\n");
		}

	}
	
	public void frequencyReportDaysAverage() {
		
		Ui.mailsText.append("=================" + "\n");
		Ui.mailsText.append("PER DAY AVERAGE" + "\n");

		Double mailsCount = (double) 0;
		Double daysCount = (double) 0;
		Double result = (double) 0;
		
		ArrayList<String> dates = new ArrayList<String>();
		HashSet uniqDates = new HashSet();
		
		for(int i = 0; i < MailsList.mailsList.size(); i++) {
			Date dateRec = MailsList.mailsList.get(i).getReceivedTime(); 
			formatter = new SimpleDateFormat("yyyyMMdd");
			String date = formatter.format(dateRec);
			dates.add(date);
			uniqDates.add(date);
		}
		
		List sortedListMail = new ArrayList(uniqDates);
		Collections.sort(sortedListMail, Collections.reverseOrder());
		Iterator iterator = sortedListMail.iterator(); 
		while (iterator.hasNext()){
				String dat = iterator.next().toString();
				int occurrences = Collections.frequency(dates, dat);
				daysCount++;
				mailsCount = mailsCount + occurrences;
		}
		
		result = (double)mailsCount / (double)daysCount;
		
		Ui.mailsText.append(result + "\n");
		
		
		Ui.convText.append("=================" + "\n");
		Ui.convText.append("PER DAY AVERAGE" + "\n");

		Double mailsCountConv = (double) 0;
		Double daysCountConv = (double) 0;
		Double resultConv = (double) 0;
		
		ArrayList<String> convDates = new ArrayList<String>();
		HashSet uniqConvDates = new HashSet();
		
		for(int i = 0; i < MailsList.conversationList.size(); i++) {
			Date dateRec = MailsList.conversationList.get(i).getFirstMailTime();
			formatter = new SimpleDateFormat("yyyyMMdd");
			String date = formatter.format(dateRec);
			convDates.add(date);
			uniqConvDates.add(date);
		}
		
		List sortedListConv = new ArrayList(uniqConvDates);
		Collections.sort(sortedListConv, Collections.reverseOrder());
		Iterator iteratorConv = sortedListConv.iterator(); 
		while (iteratorConv.hasNext()){
				String dat = iteratorConv.next().toString();
				int occurrences = Collections.frequency(convDates, dat);
				daysCountConv++;
				mailsCountConv = mailsCountConv + occurrences;
		}
		
		resultConv = (double)mailsCountConv / (double)daysCountConv;
		Ui.convText.append(resultConv + "\n");
		
	}
	
	public void frequencyReportMonths() {

		Ui.mailsText.append("=================" + "\n");
		Ui.mailsText.append("PER MONTH" + "\n");
		
		ArrayList<String> dates = new ArrayList<String>();
		HashSet uniqDates = new HashSet();
		
		for(int i = 0; i < MailsList.mailsList.size(); i++) {
			Date dateRec = MailsList.mailsList.get(i).getReceivedTime(); 
			formatter = new SimpleDateFormat("yyyyMM");
			String date = formatter.format(dateRec);
			dates.add(date);
			uniqDates.add(date);
		}
		
		List sortedListMail = new ArrayList(uniqDates);
		Collections.sort(sortedListMail, Collections.reverseOrder());
		Iterator iterator = sortedListMail.iterator(); 
		while (iterator.hasNext()){
				String dat = iterator.next().toString();
				int occurrences = Collections.frequency(dates, dat);
				Ui.mailsText.append(dat.substring(4,6) + "-" + dat.substring(0,4) +  ":  " + occurrences + "\n");
		}
		
		
		Ui.convText.append("=================" + "\n");
		Ui.convText.append("PER MONTH" + "\n");
		
		ArrayList<String> convDates = new ArrayList<String>();
		HashSet uniqConvDates = new HashSet();
		
		for(int i = 0; i < MailsList.conversationList.size(); i++) {
			Date dateRec = MailsList.conversationList.get(i).getFirstMailTime();
			formatter = new SimpleDateFormat("yyyyMM");
			String date = formatter.format(dateRec);
			convDates.add(date);
			uniqConvDates.add(date);
		}
		
		List sortedListConv = new ArrayList(uniqConvDates);
		Collections.sort(sortedListConv, Collections.reverseOrder());
		Iterator iteratorConv = sortedListConv.iterator(); 
		while (iteratorConv.hasNext()){
				String dat = iteratorConv.next().toString();
				int occurrences = Collections.frequency(convDates, dat);
				Ui.convText.append(dat.substring(4,6) + "-" + dat.substring(0,4) +  ":  " + occurrences + "\n");
		}

	}
	
	public void frequencyReportMonthsAverage() {
		
		Ui.mailsText.append("=================" + "\n");
		Ui.mailsText.append("PER MONTH AVERAGE" + "\n");

		Double mailsCount = (double) 0;
		Double daysCount = (double) 0;
		Double result = (double) 0;
		
		ArrayList<String> dates = new ArrayList<String>();
		HashSet uniqDates = new HashSet();
		
		for(int i = 0; i < MailsList.mailsList.size(); i++) {
			Date dateRec = MailsList.mailsList.get(i).getReceivedTime(); 
			formatter = new SimpleDateFormat("yyyyMM");
			String date = formatter.format(dateRec);
			dates.add(date);
			uniqDates.add(date);
		}
		
		List sortedListMail = new ArrayList(uniqDates);
		Collections.sort(sortedListMail, Collections.reverseOrder());
		Iterator iterator = sortedListMail.iterator(); 
		while (iterator.hasNext()){
				String dat = iterator.next().toString();
				int occurrences = Collections.frequency(dates, dat);
				daysCount++;
				mailsCount = mailsCount + occurrences;
		}
		
		result = (double)mailsCount / (double)daysCount;
		
		Ui.mailsText.append(result + "\n");
		
		Ui.convText.append("=================" + "\n");
		Ui.convText.append("PER MONTH AVERAGE" + "\n");

		Double mailsCountConv = (double) 0;
		Double daysCountConv = (double) 0;
		Double resultConv = (double) 0;
		
		ArrayList<String> convDates = new ArrayList<String>();
		HashSet uniqConvDates = new HashSet();
		
		for(int i = 0; i < MailsList.conversationList.size(); i++) {
			Date dateRec = MailsList.conversationList.get(i).getFirstMailTime();
			formatter = new SimpleDateFormat("yyyyMM");
			String date = formatter.format(dateRec);
			convDates.add(date);
			uniqConvDates.add(date);
		}
		
		List sortedListConv = new ArrayList(uniqConvDates);
		Collections.sort(sortedListConv, Collections.reverseOrder());
		Iterator iteratorConv = sortedListConv.iterator(); 
		while (iteratorConv.hasNext()){
				String dat = iteratorConv.next().toString();
				int occurrences = Collections.frequency(convDates, dat);
				daysCountConv++;
				mailsCountConv = mailsCountConv + occurrences;
		}
		
		resultConv = (double)mailsCountConv / (double)daysCountConv;
		Ui.convText.append(resultConv + "\n");
		
	}
	
	public void moveCaretUp() {
		Ui.mailsText.setCaretPosition(0);
		Ui.convText.setCaretPosition(0);
		
	}
	
}
