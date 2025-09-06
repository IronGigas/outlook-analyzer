
public class Reports {

	public void countryReport() {
		CountryReport cr = new CountryReport();
		cr.countryReport();
	}

	public void categoryReportUn() {
		CategoryReportUnseparated cru = new CategoryReportUnseparated();
		cru.categoryReportUn();
	}
	
	public void categoryReportSe() {
		CategoryReportSeparated crs = new CategoryReportSeparated();
		crs.categoryReportSe();
	}
	
	public void quantityReport() {
		QuantityReport rq = new QuantityReport();
		rq.quantityReport();
	}
	
	public void frequencyReport() {
		FrequencyReport fr = new FrequencyReport();
		fr.frequencyReportClear();
		fr.frequencyReportMonthsAverage();
		fr.frequencyReportMonths();
		fr.frequencyReportDaysAverage();
		fr.frequencyReportDays();
		fr.moveCaretUp();
	}
	
}
