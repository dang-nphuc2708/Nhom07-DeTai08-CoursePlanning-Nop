public class Course {
    public final String courseId;
    public final String courseName;
    public final int credits;
    public Course(String courseId, String courseName, int credits){
        if (courseId == null || courseId.isEmpty()|| courseName == null || courseName.trim().isEmpty() || credits <= 0){
            throw new IllegalArgumentException("Thong tin mon hoc khong hop le! ");
        }
        for (int i = 0; i< courseId.length(); i++){
            if(Character.isWhitespace(courseId.charAt(i))){
                throw new IllegalArgumentException("Ma mon khong hop le! ");
            }
        }
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
    }
}
