package tests;

import base.BaseTest;
import pages.SamplePage;
import org.testng.annotations.Test;

public class SampleTest extends BaseTest {
    @Test
    public void testSampleButton() {
        SamplePage page = new SamplePage(driver);
        page.clickSampleButton();
        // Add assertions as needed
    }
}
