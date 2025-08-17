package com.vertabelo;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.codehaus.plexus.util.Base64;

/**
 * Mojo used to download a file from Vertabelo API based on the following parameters:
 * - filename - name of XML destination file
 * - apiToken: User's Vertabelo API Token
 * - modelId: Id of the Vertabelo model
 * - modelTag (optional): version tag of the model
 *
 * @author Krzysztof Waraksa
 */
abstract public class VertabeloBaseMojo extends AbstractMojo {

    public final String API_ADDR = "https://my.vertabelo.com/model";

    abstract String getHttpAcceptHeader();

    public void download(String apiToken, String modelId, String modelTag, String filename) throws MojoExecutionException {
        if (apiToken == null) {
            throw new MojoExecutionException("Vertabelo api token not set");
        }
        if (modelId == null) {
            throw new MojoExecutionException("Vertabelo model id not set");
        }

        URL url;
        try {
            if (modelTag != null) {
                url = new URL(API_ADDR + "/" + modelId + "/" + modelTag);
            } else {
                url = new URL(API_ADDR + "/" + modelId);
            }
        } catch (MalformedURLException ex) {
            throw new MojoExecutionException("Incorrect URL parameters", ex);
        }

        try {
            HttpURLConnection con = (HttpURLConnection) (url.openConnection());
            String basicAuth = "Basic " + new String(new Base64().encode((apiToken + ":").getBytes()));
            con.setRequestProperty("Authorization", basicAuth);
            con.setRequestProperty("Accept", getHttpAcceptHeader());
            File file = new File("./" + filename);
            file.getParentFile().mkdirs();
            file.createNewFile();
            BufferedInputStream bis = new BufferedInputStream(con.getInputStream());
            BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(file));
            int i;
            while ((i = bis.read()) != -1) {
                bos.write(i);
            }
            bos.flush();
            bis.close();
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }
}
