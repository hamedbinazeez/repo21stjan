$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("D:/Eclipse/FreeCRMBDDFramework/src/main/java/Features/tagging.feature");
formatter.feature({
  "line": 1,
  "name": "My Title of this feature",
  "description": "",
  "id": "my-title-of-this-feature",
  "keyword": "Feature"
});
formatter.background({
  "line": 2,
  "name": "launching driver",
  "description": "",
  "type": "background",
  "keyword": "Background"
});
formatter.scenario({
  "line": 20,
  "name": "search call",
  "description": "",
  "id": "my-title-of-this-feature;search-call",
  "type": "scenario",
  "keyword": "Scenario",
  "tags": [
    {
      "line": 19,
      "name": "@regressiontest"
    },
    {
      "line": 19,
      "name": "@endtoend"
    }
  ]
});
formatter.step({
  "line": 21,
  "name": ": this is valid call",
  "keyword": "Given "
});
formatter.match({
  "location": "taggingstepdefin.this_is_valid_call()"
});
formatter.result({
  "duration": 161221400,
  "status": "passed"
});
formatter.background({
  "line": 2,
  "name": "launching driver",
  "description": "",
  "type": "background",
  "keyword": "Background"
});
formatter.scenario({
  "line": 32,
  "name": "search forms",
  "description": "",
  "id": "my-title-of-this-feature;search-forms",
  "type": "scenario",
  "keyword": "Scenario",
  "tags": [
    {
      "line": 31,
      "name": "@regressiontest"
    },
    {
      "line": 31,
      "name": "@endtoend"
    }
  ]
});
formatter.step({
  "line": 33,
  "name": ": this is valid froms",
  "keyword": "Given "
});
formatter.match({
  "location": "taggingstepdefin.this_is_valid_froms()"
});
formatter.result({
  "duration": 35400,
  "status": "passed"
});
});