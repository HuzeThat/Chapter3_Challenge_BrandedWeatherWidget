
import java.net.URL;


//package style;
// The path starts with a / and uses forward slashes


// Then, the NullPointerException is avoided because cssURL is not null
//scene.getStylesheets().add(cssURL.toExternalForm()); // This is the line that's currently failing at 174


public class css {
    /* style.css - Aero Dynamics brand styles */
//URL cssURL = getClass().getResource("/css/style.css");

.root-pane {
    -fx-background-color: #0B2545; /* navy */
    -fx-font-family: "Open Sans", "Segoe UI", sans-serif;
    -fx-padding: 8;
}

.top-box {
    -fx-border-color: transparent;
    -fx-padding: 8 12;
}

.city-label {
    -fx-text-fill: #BFC7CF;
    -fx-font-size: 22px;
    -fx-font-weight: bold;
    -fx-font-family: "Roboto Mono", monospace;
    -fx-letter-spacing: 0.8px;
}

.temp-label {
    -fx-text-fill: white;
    -fx-font-size: 56px;
    -fx-font-weight: bold;
    -fx-font-family: "Roboto Mono", monospace;
}

.cond-label {
    -fx-text-fill: #BFC7CF;
    -fx-font-size: 16px;
}

.metric-label {
    -fx-text-fill: #BFC7CF;
    -fx-font-size: 13px;
    -fx-font-weight: 600;
}

.flight-indicator {
    -fx-font-size: 14px;
    -fx-padding: 6px 10px;
    -fx-background-radius: 6px;
    -fx-text-fill: white;
}

/* flight condition color classes */
.cond-good {
    -fx-background-color: #2E8B57; /* greenish */
}
.cond-marginal {
    -fx-background-color: #F2A21B; /* orange */
}
.cond-poor {
    -fx-background-color: #D64545; /* red */
}

/* Compass and aircraft */
.compass-outer {
    -fx-stroke: #BFC7CF;
}
.aircraft-shape {
    -fx-fill: #F26B21; /* safety orange */
    -fx-stroke: #F26B21;
}
.needle {
    -fx-stroke: #BFC7CF;
}

.compass-label {
    -fx-text-fill: #BFC7CF;
    -fx-font-size: 12px;
    -fx-font-weight: bold;
}

/* Forecast */
.forecast-box {
    -fx-padding: 8 0 6 8;
}
.forecast-item {
    -fx-background-color: rgba(191,199,207,0.06);
    -fx-padding: 8;
    -fx-border-radius: 6;
    -fx-background-radius: 6;
    -fx-alignment: center;
    -fx-min-width: 110px;
}
.forecast-day {
    -fx-text-fill: #BFC7CF;
    -fx-font-size: 12px;
}
.forecast-icon {
    -fx-text-fill: #F26B21;
    -fx-font-size: 20px;
    -fx-font-weight: bold;
}
.forecast-temps {
    -fx-text-fill: white;
    -fx-font-size: 12px;
}

/* Controls */
.bottom-box {
    -fx-background-color: transparent;
    -fx-padding: 10;
}
.city-field {
    -fx-pref-width: 220px;
    -fx-background-radius: 6;
    -fx-border-radius: 6;
    -fx-padding: 6 8;
}
.refresh-button {
    -fx-background-color: #F26B21;
    -fx-text-fill: white;
    -fx-font-weight: bold;
    -fx-background-radius: 6;
    -fx-padding: 6 10;
}
.refresh-button:disabled {
    -fx-opacity: 0.5;
}

/* last update */
.last-update {
    -fx-text-fill: #BFC7CF;
}

/* small tweaks */
.label {
    -fx-font-size: 12px;
}

    
}
