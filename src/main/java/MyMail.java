import java.util.Date;

public class MyMail {

	private int id;
	private String conversationIndex;
	private String conversationTopic;
	private String from;
	private String subject;
	private Date receivedTime;
	private String categories;
	private String coutry;
	private int size;
	private String attach;
	private String to;
	private String cc;
	private String readed;
	private int conversationQty;
	
	MyMail( int idFromMail,
			String conversationIndexfromMail, 
			String conversationTopicFromMail,
			String fromFromMail,
			String coutryFromMail,
			String subjectFromMail,
			Date receivedFromMail,
			String categoriesFromMail,
			int sizeFromMail,
			int attachmentsFromMail,
			String toFromMail,
			String ccFromMail,
			boolean readedFromMail ) {
		
		id = idFromMail;
		conversationIndex = conversationIndexfromMail;
		conversationTopic = conversationTopicFromMail;
		from = fromFromMail;
		coutry = coutryFromMail;
		subject = subjectFromMail;
		receivedTime = receivedFromMail;
		categories = categoriesFromMail;
		size = (int) Math.ceil((double)sizeFromMail / (double)1024);
		if(attachmentsFromMail > 0){attach = "Yes";}else{attach = "No";}
		to = toFromMail;
		cc = ccFromMail;
		if(readedFromMail == true){readed = "Unread";}else{readed = "Read";}
		
		boolean thisIsDuble = false;
		
		//check dubles
		if(Ui.concatenateBox.isSelected() == true){
			for(int i = 0; i < MailsList.mailsList.size(); i++){
				if(conversationIndex.equals(MailsList.mailsList.get(i).getConversationIndex()) 
						&&
						receivedTime.equals(MailsList.mailsList.get(i).getReceivedTime())
						&&
						subject.equals(MailsList.mailsList.get(i).getSubject())){
					thisIsDuble = true;
				}
			}
		}
		
		if(thisIsDuble == false){MailsList.mailsList.add(this);}
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getConversationIndex() {
		return conversationIndex;
	}

	public void setConversationIndex(String conversationIndex) {
		this.conversationIndex = conversationIndex;
	}

	public String getConversationTopic() {
		return conversationTopic;
	}

	public void setConversationTopic(String conversationTopic) {
		this.conversationTopic = conversationTopic;
	}

	public String getFrom() {
		return from;
	}

	public void setFrom(String from) {
		this.from = from;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public Date getReceivedTime() {
		return receivedTime;
	}

	public void setReceivedTime(Date receivedTime) {
		this.receivedTime = receivedTime;
	}

	public String getCategories() {
		return categories;
	}

	public void setCategories(String categories) {
		this.categories = categories;
	}

	public String getCoutry() {
		return coutry;
	}

	public void setCoutry(String coutry) {
		this.coutry = coutry;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public String getAttach() {
		return attach;
	}

	public void setAttach(String attach) {
		this.attach = attach;
	}

	public String getTo() {
		return to;
	}

	public void setTo(String to) {
		this.to = to;
	}

	public String getCc() {
		return cc;
	}

	public void setCc(String cc) {
		this.cc = cc;
	}

	public String getReaded() {
		return readed;
	}

	public void setReaded(String readed) {
		this.readed = readed;
	}
	
	public int getConversationQty() {
		return conversationQty;
	}

	public void setConversationQty(int conversationQty) {
		this.conversationQty = conversationQty;
	}

}
