import { View, Text, StyleSheet, Image, TextInput } from "react-native";

export default function HomeScreen() {
  return (
    <View style={styles.container}>
      <View style={styles.topBar}>
        <Text style={styles.title}>Example 1</Text>
      </View>

      <View style={styles.imageContainer}>
        <Image
          source={require("../../assets/study.jpg")}
          style={styles.image}
        />
      </View>

      <View style={styles.buttonGrid}>
        <View style={styles.button}>
          <Text style={styles.buttonText}>BUTTON</Text>
        </View>
        <View style={styles.button}>
          <Text style={styles.buttonText}>BUTTON</Text>
        </View>
        <View style={styles.button}>
          <Text style={styles.buttonText}>BUTTON</Text>
        </View>
        <View style={styles.button}>
          <Text style={styles.buttonText}>BUTTON</Text>
        </View>
      </View>

      <View style={styles.inputContainer}>
        <TextInput
          style={styles.input}
          placeholder="Email"
          placeholderTextColor="#666"
        />
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: "#fff",
  },
  topBar: {
    backgroundColor: "#076912ff",
    padding: 40,
  },
  title: {
    color: "#fff",
    fontSize: 30,
    fontWeight: "bold",
    top: 20,
  },
  buttonGrid: {
    flex: 1,
    flexDirection: "row",
    justifyContent: "space-evenly",
    alignItems: "center",
    flexWrap: "wrap",
    margin: 50,
    gap: 80,
  },
  button: {
    backgroundColor: "#9d9797ff",
    borderRadius: 8,
    padding: 10,
    width: 120,
    alignItems: "center",
  },
  buttonText: {
    color: "#150101ff",
    fontSize: 20,
  },
  imageContainer: {
    alignItems: "center",
    marginTop: 50,
  },
  image: {
    width: 150,
    height: 150,
    marginBottom: 20,
  },
  inputContainer: {
    alignItems: "center",
    marginBottom: 40,
  },
  input: {
    width: "75%",
    height: 50,
    borderColor: "#9d9797ff",
    borderWidth: 3,
    borderRadius: 8,
    paddingHorizontal: 20,
    fontSize: 20,
    color: "#150101ff",
  },
});
