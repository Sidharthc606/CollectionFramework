package org.example.exception;

public class UnsufficientBalanceException extends Exception {
  private String message;

  public UnsufficientBalanceException(String message) {
    super(message);
    this.message=message;
  }

  @Override
  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }
}
