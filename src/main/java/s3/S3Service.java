package s3;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.nio.file.Path;


// this is just a demo file to show how to interact with S3 using AWS SDK for Java v2
// we need to handle the credentials and region properly in a real application
public class S3Service {
    public static void main(String[] args) {
        System.out.println("S3 Service is running...");

        AwsBasicCredentials awsCreds = AwsBasicCredentials.create(
                // need to replace these with valid credentials
            "asdfasdfadfasdf",
            "asdfasdfasdfasdfafsdfasdfasdfasdfsadf"
        );
        
        try(S3Client client = S3Client.builder()
                .credentialsProvider(StaticCredentialsProvider.create(awsCreds))
                .region(Region.US_EAST_1)
                .build()) {
            System.out.println("S3 Client created successfully.");

            // write your code here to interact with S3
            var putRequest = PutObjectRequest.builder()
                    .bucket("my-demo-bucket-maris")
                    .key("public/invoice.pdf")
                    .build();
            client.putObject(putRequest, Path.of("D:\\learning\\aws\\awsfiles\\invoice.pdf"));

            var getRequest = GetObjectRequest.builder()
                    .bucket("my-demo-bucket-maris")
                    .key("aws image.png")
                    .build();
            client.getObject(getRequest, Path.of("D:\\learning\\aws\\awsfiles\\aws-image.png"));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}