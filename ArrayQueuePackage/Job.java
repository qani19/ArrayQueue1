package ArrayQueuePackage;

public class Job {

    private static int nextId = 101;

    private String jobId;
    private String  stdtName;
    private String docName;
    private int page;

    public Job(String stdtName, String docName, int page) {

        if (stdtName == null || stdtName.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty");
        }

        if (docName == null || docName.trim().isEmpty()) {
            throw new IllegalArgumentException("Document name cannot be empty");
        }

        if (page <= 0) {
            throw new IllegalArgumentException("Pages must be positive");
        }

        this.jobId = "J" + nextId++;
        this.stdtName = stdtName;
        this.docName = docName;
        this.page = page;
    }

    public String getJobId() {
        return jobId;
    }

    public String getStudentName() {
        return stdtName;
    }

    public String getDocumentName() {
        return docName;
    }

    public int getPages() {
        return page;
    }

    public String toString() {
        return "Job ID: " + jobId +
                ", Student: " + stdtName +
                ", Document: " + docName +
                ", Pages: " + page;
    }
}