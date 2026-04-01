class GovernmentIdentificationCard
{
    int cardId;
    String cardType;
    String issuedAuthority;
    String issueDate;
    String expiryDate;

    public void getCardDetails()
    {
        System.out.println("\nGovernment ID Card Details:");
        System.out.println("Card Id: " + cardId);
        System.out.println("Card Type: " + cardType);
        System.out.println("Issued Authority: " + issuedAuthority);
        System.out.println("Issue Date: " + issueDate);
        System.out.println("Expiry Date: " + expiryDate);
    }
}