package org.example.lowleveldesign.stackOverFlow;

import java.util.List;

public abstract class Question {
    Long id;
    String title;
    String body;
    User author;
    List<Tag> tags;
    List<Answer> answers;
    List<Comment> comments;
    List<Vote> votes;

    public abstract void  upvote(User user);
    public abstract void  downvote(User user);
    public abstract void  addAnswer(Answer answer);
    public abstract void  addComment(Comment comment);
}
