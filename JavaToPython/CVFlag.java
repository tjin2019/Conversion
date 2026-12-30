package JavaToPython;


public class CVFlag {
    public FlagType flag;
    public String afterComment;
    public String error;
    public static enum FlagType {
        VALID,
        COMMENTED
    }
    public CVFlag() {
        this.flag = FlagType.VALID;
        this.afterComment = "";
        this.error = "";
    }

    public CVFlag(FlagType state, String afterComment, String error) {
        this.flag = state;
        this.afterComment = afterComment;
        this.error = error;
    }

    public void setFlag(FlagType flag) {
        this.flag = flag;
    } 

    public void setComment(String comment) {
        this.afterComment = comment;
    }

    public void addComment(String message) {
        if (message.isEmpty()) {return;}
        if (this.afterComment.isEmpty()) {
            this.afterComment += " " + message;
            return;
        }
        this.afterComment += ", " + message;
        return;
    }
    public void setError(String error) {
        this.error = error;
    }

    public void addError(String error) {
        if (error.isEmpty()) {return;}
        if (this.error.isEmpty()) {
            this.error += " " + error;
            return;
        }
        this.error += ", " + error;
        return;
    }

    public void reset() {
        this.flag = FlagType.VALID;
        this.afterComment = "";
        this.error = "";
    }

    public String flagExpression(String expression) {
        String output = expression;
        if (Constants.Settings.EXTRA_INFO) {
            if (this.flag == FlagType.COMMENTED) {
                output = "# " + output + " [#]" + this.afterComment;
            } else {
                output += " #" + this.afterComment;
            }
        } else if (this.flag == FlagType.COMMENTED) {
            output = "# " + output;
        }
        if (!this.error.isEmpty()) { output += " [!]" + this.error; }
        return output;
        
    }
}
