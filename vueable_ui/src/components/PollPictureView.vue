<template> 


    <div>
        <div class="row card-container">
            <div class="col poll-card" v-for="poll in polls" :key="poll.pollId">
                <div class="poll-info">
                
                         <div class="poll-image">
                            <img :src="require('@/assets/a01.png')" alt="Poll image" class="poll-img" />
                        </div>

        		<div class="poll-name"><a :href="'#poll/' +  poll.pollId"  target="_blank" class="poll-link">{{ poll.question }}</a></div>
		  	        		<div class="poll-detail">{{ poll.createdDate }}</div>
	        		<div class="poll-detail">{{ poll.expiresDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        polls: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.poll-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.poll-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.poll-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.poll-info {
    margin-top: 0px;
}

.poll-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.poll-details p {
    margin-top: 0px;
    text-align: left;
}

.poll-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.poll-image {
	height: 200px;

}

.poll-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
