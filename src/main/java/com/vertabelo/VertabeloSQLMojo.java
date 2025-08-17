package com.vertabelo;

import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;

/**
 * Mojo used to download SQL file from Vertabelo API based on the following parameters:
 * - destSQLFile - name of SQL destination file
 * - apiToken: User's Vertabelo API Token
 * - modelId: id of the Vertabelo model
 * - modelTag (optional): version tag of the model
 *
 * @author Krzysztof Waraksa
 */
@Mojo(name = "vertabeloSQL")
public class VertabeloSQLMojo extends VertabeloBaseMojo {

    public final String API_ADDR = "https://my.vertabelo.com/model";

    @Parameter
    String apiToken;

    @Parameter
    String modelId;

    @Parameter
    String modelTag;

    @Parameter(defaultValue = "model.sql")
    String destSQLFile;

    @Override
    String getHttpAcceptHeader() {
        return "text/sql";
    }

    @Override
    public void execute() throws MojoExecutionException {
        download(apiToken, modelId, modelTag, destSQLFile);
    }
}
