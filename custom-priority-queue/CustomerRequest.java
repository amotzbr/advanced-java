import java.util.Objects;

public class CustomerRequest {
     String clientName;
     int clientId;
     String requestInfo;

    public CustomerRequest(String clientName,int clientId,String requestInfo) {
        this.clientName = clientName;
        this.clientId=clientId;
        this.requestInfo=requestInfo;
    }

    public String getClientName() {
        return clientName;
    }

    public int getClientId() {
        return clientId;
    }

    public String getRequestInfo() {
        return requestInfo;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public void setRequestInfo(String requestInfo) {
        this.requestInfo = requestInfo;
    }

    @Override
    public boolean equals(Object obj) {
        if (this==obj)
            return true;
        if(obj==null ||this.getClass()!=obj.getClass())
            return false;
        CustomerRequest request=(CustomerRequest)obj;
        return this.getClientId()==request.getClientId() && (this.getRequestInfo().equals(request.getRequestInfo()));

    }

    @Override
    public String toString() {
        return "CustomerRequest{" +
                "clientName='" + clientName + '\'' +
                ", clientId=" + clientId +
                ", requestInfo='" + requestInfo + '\'' +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(clientId,requestInfo);
    }
}
